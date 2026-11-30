/*
 * QuadraticTest.java
*/
package sysc;

// builtins for redirecting stdout and stdin for the Quadratic main() method
// and for solveQuadratic()
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;


// JUnit imports
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.api.Test;
import org.junitpioneer.jupiter.json.JsonClasspathSource;
import org.junitpioneer.jupiter.json.Property;


public class QuadraticCombinatorialTest {

    // threshold from Quadratic.java
    private static final double ERROR = 0.00000001;

    // -------------------------------------------------------------------------
    //                          Combinatorial Tests
    // -------------------------------------------------------------------------


    // TODO Complete
    @ParameterizedTest
    @JsonClasspathSource("main-combinatorial.json")
    public void testCombinatorialMain(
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

    // TODO Imaginary roots
    @ParameterizedTest
    @JsonClasspathSource("solveQuadratic-combinatorial.json")
    public void testCombinatorialSolveQuadratic(
        @org.junitpioneer.jupiter.json.Property("a") double a,
        @org.junitpioneer.jupiter.json.Property("b") double b,
        @org.junitpioneer.jupiter.json.Property("c") double c
    ) {

        try {

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream printStream = new PrintStream(baos);
            PrintStream old = System.out;

            System.setOut(printStream);

            // reason for calling this first is that it will throw for
            // bad values, and we don't need to error-check the oracle for this
            Quadratic.solveQuadratic(a, b, c);

            String outputString = baos.toString();

            System.out.flush();
            System.setOut(old);

            double discrmin = b*b - (4 * a * c);

            if (discrmin < 0) {

                System.out.println(discrmin);
                assertTrue(outputString.contains("i"));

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
                    boolean x1WithinError =
                        Math.abs(actualx1 - expectedx1) < ERROR ? true : false;

                    System.out.println(actualx1);
                    System.out.println(expectedx1);

                    assertTrue(x1WithinError);
                }

                if (!Double.isNaN(actualx2)) {
                    boolean x2WithinError =
                        Math.abs(actualx2 - expectedx2) < ERROR ? true : false;

                    assertTrue(x2WithinError);
                }
            }



        } catch (Exception thrownException) {
            assertEquals(
                ArithmeticException.class,
                thrownException.getClass(),
                "Threw incorrect exception or otherwise."
            );
        }
    }

}
