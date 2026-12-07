/*
 * QuadraticCategoryPartitionTest.java
 *
 * Use of AI statement: AI was used to demonstrate how to use
 * java.io.ByteArrayInputStream in combination with InputStream. The role of AI
 * was limited to examples of using java.io.ByteArrayInputStream to write to
 * general programs accepting inputs from standard input. AI was not used to
 * write or design these tests.
 * The specific AI model used as a free license of GPT-6 Luna.
*/
package sysc;

// builtins for redirecting stdout and stdin for the Quadratic main() method
// and for solveQuadratic()
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;


// JUnit imports
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.params.ParameterizedTest;
import org.junitpioneer.jupiter.json.JsonClasspathSource;
import org.junitpioneer.jupiter.json.Property;


public class QuadraticCategoryPartitionTest {

    // threshold from Quadratic.java
    private static final double ERROR = 0.00000001;

    // -------------------------------------------------------------------------
    //                          Category-Patition Tests
    // -------------------------------------------------------------------------


    @ParameterizedTest
    @JsonClasspathSource("main-category-partition.json")
    public void testCategoryPartitionMain(
        @org.junitpioneer.jupiter.json.Property("a") String a,
        @org.junitpioneer.jupiter.json.Property("b") String b,
        @org.junitpioneer.jupiter.json.Property("c") String c
    ) {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(baos);
        InputStream oldIn = System.in;
        PrintStream oldOut = System.out;

        String entireOutput = "";
        String mainStringArgs = "";
        Double aDouble = Double.NaN;

        boolean invalidFlag = false;
        boolean zeroFlag = false;

        if ("invalid".equals(a)) {
            mainStringArgs = String.join(
                System.lineSeparator(), a, "-1.0", "4", "3", "n", ""
            );
            invalidFlag = true;

        } else if (Double.parseDouble(a) == 0.0) {
            mainStringArgs = String.join(
                System.lineSeparator(), a, "-1.0", "4", "3", "n", ""
            );

            zeroFlag = true;

        } else if ("invalid".equals(b)) {

            mainStringArgs = String.join(
                System.lineSeparator(), a, b, "-1.0", "4", "3", "n", ""
            );
            invalidFlag = true;

        } else if ("invalid".equals(c)) {

            mainStringArgs = String.join(
                System.lineSeparator(), a, b, c, "-1.0", "4", "3", "n", ""
            );
            invalidFlag = true;

        } else {
            mainStringArgs = String.join(
                System.lineSeparator(), a, b, c, "n", ""
            );

            aDouble = Double.parseDouble(a);

        }

        ByteArrayInputStream bais = new ByteArrayInputStream(
            mainStringArgs.getBytes(StandardCharsets.UTF_8)
        );

        System.setIn(bais);
        System.setOut(printStream);

        try {

            Quadratic.main(new String[0]);
            printStream.flush();

            entireOutput = baos.toString();

        } finally {

            System.out.flush();
            System.setIn(oldIn);
            System.setOut(oldOut);

            // regardless of input, the output will always contain the
            // following strings, so check them exactly.
            assert(entireOutput.contains(
                "Welcome to Quadratic Equation Solver.\n"
            ));
            assert(entireOutput.contains(
                "A quadratic equation can be written in the form ax^2 + bx + c = 0, where x is an unknown, a, b, and c are constants, and a is not zero.\n" +
                "Given values for a, b, and c, this program will produce the two roots of the equation. Both real and complex roots are supported, but not complex coefficients.\n" +
                "Press Ctrl+C to quit at any time."
            ));
            assert(entireOutput.contains("Enter a value for 'a':"));

            if (!invalidFlag || !zeroFlag) {
                assert(entireOutput.contains("Enter a value for 'b':"));
                assert(entireOutput.contains("Enter a value for 'c':"));
            }

            if (invalidFlag) {
                assert(entireOutput.contains(
                    "The value you entered is not allowed! Please enter a number. E.g. 4, 0.3, -12"
                ));
            }

            if (zeroFlag) {
                assert(entireOutput.contains("'a' cannot be zero!"));
            }

            assert(entireOutput.contains("Would you like to try again? [y/n]"));
            assert(entireOutput.contains(
                "Thank you for using Quadratic Equation Solver!"
            ));
        }
    }

    @ParameterizedTest
    @JsonClasspathSource("solveQuadratic-category-partition.json")
    public void testCategoryPartitionSolveQuadratic(
        @org.junitpioneer.jupiter.json.Property("a") double a,
        @org.junitpioneer.jupiter.json.Property("b") double b,
        @org.junitpioneer.jupiter.json.Property("c") double c
    ) {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(baos);
        PrintStream old = System.out;

        System.setOut(printStream);

        try {

            // reason for calling this first is that it will throw for
            // bad values, and we don't need to error-check the oracle for this
            Quadratic.solveQuadratic(a, b, c);

        } catch (Exception thrownException) {
            assertEquals(
                ArithmeticException.class,
                thrownException.getClass(),
                "Threw incorrect exception or otherwise."
            );

        } finally {

            String outputString = baos.toString();

            System.out.flush();
            System.setOut(old);

            double discrmin = b*b - (4 * a * c);

            if (discrmin < 0) {

                double sqrt = Math.sqrt(-1 * discrmin);
                double expectedReal = (-1*b)/(2*a);
                double expectedImaginary = sqrt/(2*a);
                double expectedImaginaryC = expectedImaginary;

                double actualReal = Double.NaN;
                double actualImaginary = Double.NaN;

                for (String line : baos.toString().split("\\R")) {
                    String[] parts = line.split("=", 2);

                    String right = parts[1].trim();
                    assertTrue(right.contains("i"));

                    right = right.substring(0, right.length() - 1);

                    expectedImaginaryC = parts[0].trim().equals("x1")
                        ? expectedImaginary : -expectedImaginary;

                    // horrible if loop but otherwise would probably need to
                    // rewrite the entire complex parser. Due to the funny case
                    // of double minus signs in the output of solveQuadratic.
                    if (right.startsWith("--")) {
                        actualImaginary = parseImaginary(right.substring(2));
                    } else if (right.isEmpty() || right.equals("-")) {
                        actualImaginary = parseImaginary(right);
                    } else {

                        // this is specifically checking if the imaginary part
                        // is negative or positive
                        int sign = right.lastIndexOf("+");

                        if (sign >= 0) {

                            // if there is a space, we expect a real portion
                            if (right.contains(" ")) {

                                actualReal = Double.parseDouble(
                                    right.substring(0, sign).trim()
                                );
                                actualImaginary = parseImaginary(
                                    right.substring(sign + 1).trim()
                                );

                            } else { // only an imaginary, positive or negative
                                actualImaginary = parseImaginary(right.trim());
                            }

                        } else {

                            if (right.contains(" ")) {
                                String[] negParts = right.trim().split("\\s+");

                                // yikes
                                if (expectedReal == 0.0) {
                                    actualImaginary = Double.parseDouble(negParts[negParts.length - 1]);

                                    if (negParts[0].equals("-")) {
                                        actualImaginary = -actualImaginary;
                                    }
                                } else {
                                    String rString = negParts[0];
                                    String iString = negParts[negParts.length - 1];

                                    actualReal = Double.parseDouble(rString);

                                    if (!Double.isNaN(actualImaginary)) { actualImaginary = Double.parseDouble(iString); }

                                    if (negParts[1].equals("-")) {
                                        actualImaginary = -actualImaginary;
                                    } else {
                                        actualImaginary = Double.parseDouble(right.trim());
                                    }
                                }

                            } else {
                                actualImaginary = Double.parseDouble(right.trim());
                            }


                        }
                    }
                } // end main for

                // guard in case there is no real aspect
                if (!Double.isNaN(actualReal) && !(expectedReal == 0.0)) {
                    boolean realWithinError =
                        Math.abs(actualReal - expectedReal) < ERROR ? true : false;

                        // System.out.println(actualReal);
                        // System.out.println(actualImaginary);

                    assertTrue(realWithinError);
                }

                boolean imaginaryWithinError =
                    Math.abs(actualImaginary - expectedImaginaryC) < ERROR
                        ? true : false;

                assertTrue(imaginaryWithinError);

            } else {
                double sqrt = Math.sqrt(discrmin);
                // cannot use Math.signum as Quadratic treats 0 as -1 sign
                double sign = b > 0 ? 1 : -1;
                double q = (-0.5) * (b + sign*sqrt);
                double expectedx1 = (Double) q / a;
                double expectedx2 = (Double) c / q;

                String formattedx1 = String.valueOf(expectedx1);
                String formattedx2 = String.valueOf(expectedx2);

                double actualx1 = Double.NaN;
                double actualx2 = Double.NaN;

                for (String line : baos.toString().split("\\R")) {
                    String[] parts = line.split("=", 2);
                    if (parts.length == 2) {
                        double value = Double.parseDouble(parts[1].trim());
                        if (parts[0].trim().equals("x1")) {
                            actualx1 = value;
                        } else if (parts[0].trim().equals("x2")) {
                            actualx2 = value;
                        }
                    }
                }

                if (!Double.isNaN(actualx1)) {
                    boolean x1WithinErr =
                        Math.abs(actualx1 - expectedx1) < ERROR ? true : false;

                    // System.out.println(actualx1);
                    // System.out.println(expectedx1);

                    assertTrue(x1WithinErr);
                }

                if (!Double.isNaN(actualx2)) {
                    boolean x2WithinErr =
                        Math.abs(actualx2 - expectedx2) < ERROR ? true : false;

                    assertTrue(x2WithinErr);
                }
            }
        }
    } // testCategoryPartitionSolveQuadratic


    // helper function to cover the edge case of when the coefficient of the
    // imaginare number is -1 or +1. In which case the digit is omitted and
    // thereby unparseable directly by parseDouble.
    private static double parseImaginary(String iString) {
        iString = iString.trim();
        if (iString.equals("")) {
            return 1.0;
        } else if (iString.equals("-")) {
            return -1.0;
        } else {
            return Double.parseDouble(iString);
        }
    }

}
