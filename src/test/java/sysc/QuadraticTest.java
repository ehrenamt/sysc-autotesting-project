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


public class QuadraticTest {

    // threshold from Quadratic.java
    private static final double ERROR = 0.00000001;

    // -------------------------------------------------------------------------
    //                          Combinatorial Tests
    // -------------------------------------------------------------------------


    // TODO Complete
    // @ParameterizedTest
    // @JsonClasspathSource("main-combinatorial.json")
    // public void testCombinatorialMain(
    //     @org.junitpioneer.jupiter.json.Property("a") String a,
    //     @org.junitpioneer.jupiter.json.Property("b") String b,
    //     @org.junitpioneer.jupiter.json.Property("c") String c
    // ) {
    //
    //     ByteArrayInputStream bais = new ByteArrayInputStream(
    //         "1\n-3\n2\nn\n".getBytes(StandardCharsets.UTF_8)
    //     );
    //
    //     String mainStringArgs = String.join(
    //         System.lineSeparator(), a, b, c, "quit", ""
    //     );
    //
    // }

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

            double discrmin = b*b - (4 * a * c);

            if (discrmin < 0) {

                assertTrue(true);

            } else {
                double sqrt = Math.sqrt(discrmin);
                double q = (-0.5) * (b + Math.signum(b)*sqrt);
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

                    // assertTrue(baos.toString().contains(formattedx1));
                    // assertTrue(baos.toString().contains(formattedx2));
                    assertTrue(x1WithinError);
                }

                if (!Double.isNaN(actualx2)) {
                    boolean x2WithinError =
                        Math.abs(actualx2 - expectedx2) < ERROR ? true : false;

                    assertTrue(x2WithinError);
                }
            }

            System.out.flush();
            System.setOut(old);

        } catch (Exception thrownException) {
            assertEquals(
                ArithmeticException.class,
                thrownException.getClass(),
                "Threw incorrect exception or otherwise."
            );
        }
    }


    // -------------------------------------------------------------------------
    //                          Metamorphic Tests
    // -------------------------------------------------------------------------

    /*
     * Testing for a changing relation:
     * The seed is the triplet values of a, b, and c, where b is a negative
     * integer, which results in two valid roots s1 and s2 after passing the
     * seed into main().
     * The follow-up input a', b', and c' is derived from the seed where a' and
     * c' equal a and c respectively, where as b' is the absolute value of b.
     * Passing a', b' and c' into main() yields f1 and f2 such that f1 < s1
     * and f2 < s2.
     */
    @Test
    void testMetamorphicPositiveBRoots() {

        // seed triplet
        double bSeed = -10;
        double aSeed = 2;
        double cSeed = 4;

        String aSeedStr = String.valueOf(aSeed);
        String bSeedStr = String.valueOf(bSeed);
        String cSeedStr = String.valueOf(cSeed);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(baos);
        PrintStream oldOut = System.out;

        String mainStringArgs = String.join(
            System.lineSeparator(), aSeedStr, bSeedStr, cSeedStr, "quit", ""
        );

        InputStream old = System.in;

        ByteArrayInputStream baisSeed = new ByteArrayInputStream(
            mainStringArgs.getBytes(StandardCharsets.UTF_8)
        );

        System.setIn(baisSeed);
        System.setOut(printStream);

        Quadratic.main(new String[0]);
        printStream.flush();

        double x1Seed = Double.NaN;
        double x2Seed = Double.NaN;


        // this needs to be slightly different from the
        for (String line : baos.toString().split("\\R")) {
            String[] parts = line.split("=", 2);

            if (parts.length != 2) {
                continue;
            }

            String root = parts[0].trim();

            if (!root.equals("x1") && !root.equals("x2")) { continue; }

            double value = Double.parseDouble(parts[1].trim());
            if (parts[0].trim().equals("x1")) {
                x1Seed = value;
            } else if (parts[0].trim().equals("x2")) {
                x2Seed = value;
            }
        }

        baos.reset();

        // follow-up
        double bFollow = Math.abs(bSeed);
        double aFollow = aSeed;
        double cFollow = cSeed;

        String aFollowStr = String.valueOf(aFollow);
        String bFollowStr = String.valueOf(bFollow);
        String cFollowStr = String.valueOf(cFollow);

        String mainFollowUpArgs = String.join(
            System.lineSeparator(),
            aFollowStr, bFollowStr, cFollowStr, "quit", ""
        );

        ByteArrayInputStream baisFollowUp = new ByteArrayInputStream(
            mainFollowUpArgs.getBytes(StandardCharsets.UTF_8)
        );

        System.setIn(baisFollowUp);

        Quadratic.main(new String[0]);
        printStream.flush();

        double x1FollowUp = Double.NaN;
        double x2FollowUp = Double.NaN;

        for (String line : baos.toString().split("\\R")) {
            String[] parts = line.split("=", 2);

            if (parts.length != 2) {
                continue;
            }

            String root = parts[0].trim();

            if (!root.equals("x1") && !root.equals("x2")) { continue; }

            double value = Double.parseDouble(parts[1].trim());
            if (parts[0].trim().equals("x1")) {
                x1FollowUp = value;
            } else if (parts[0].trim().equals("x2")) {
                x2FollowUp = value;
            }
        }

        System.setIn(old);
        System.setOut(oldOut);

        double[] seedResults = {x1Seed, x2Seed};
        double[] followUpResults = {x1FollowUp, x2FollowUp};

        // we need to sort the results because due to the solveQuadratic
        // method, there isn't a specific ordering (so to speak)
        // with regards to which root is labeled x1 or x2. So to check if
        // a root has "shifted" decreased or increased by our shift
        // we must
        Arrays.sort(seedResults);
        Arrays.sort(followUpResults);

        assertTrue(followUpResults[0] < seedResults[0]);
        assertTrue(followUpResults[1] < seedResults[1]);
    }


    /*
     * Testing for a linear relation:
     * The seed is the two roots s1 and s2 of a given call to main() which results in two
     * valid roots.
     * The follow-up input is calculated by multiplying the cofficients a, b,
     * and c by n, where n is a positive scalar. The follow up input produces
     * two roots f1 and f2. We expect s1 = f1 and s2 = f2.
     */
    @Test
    void testMetamorphicLinearCoefficients() {

        // seed triplet
        double aSeed = 1;
        double bSeed = -4;
        double cSeed = 3;

        String aSeedStr = String.valueOf(aSeed);
        String bSeedStr = String.valueOf(bSeed);
        String cSeedStr = String.valueOf(cSeed);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(baos);
        PrintStream oldOut = System.out;

        String mainStringArgs = String.join(
            System.lineSeparator(), aSeedStr, bSeedStr, cSeedStr, "quit", ""
        );

        InputStream old = System.in;

        ByteArrayInputStream baisSeed = new ByteArrayInputStream(
            mainStringArgs.getBytes(StandardCharsets.UTF_8)
        );

        System.setIn(baisSeed);
        System.setOut(printStream);

        Quadratic.main(new String[0]);
        printStream.flush();

        double x1Seed = Double.NaN;
        double x2Seed = Double.NaN;

        // this needs to be slightly different from the
        for (String line : baos.toString().split("\\R")) {
            String[] parts = line.split("=", 2);

            if (parts.length != 2) {
                continue;
            }

            String root = parts[0].trim();

            if (!root.equals("x1") && !root.equals("x2")) { continue; }

            double value = Double.parseDouble(parts[1].trim());
            if (parts[0].trim().equals("x1")) {
                x1Seed = value;
            } else if (parts[0].trim().equals("x2")) {
                x2Seed = value;
            }
        }

        baos.reset();

        // follow-up
        double coefficient = 2;
        double aFollow = aSeed * coefficient;
        double bFollow = bSeed * coefficient;
        double cFollow = cSeed * coefficient;

        String aFollowStr = String.valueOf(aFollow);
        String bFollowStr = String.valueOf(bFollow);
        String cFollowStr = String.valueOf(cFollow);

        String mainFollowUpArgs = String.join(
            System.lineSeparator(),
            aFollowStr, bFollowStr, cFollowStr, "quit", ""
        );

        ByteArrayInputStream baisFollowUp = new ByteArrayInputStream(
            mainFollowUpArgs.getBytes(StandardCharsets.UTF_8)
        );

        System.setIn(baisFollowUp);

        Quadratic.main(new String[0]);
        printStream.flush();

        double x1FollowUp = Double.NaN;
        double x2FollowUp = Double.NaN;

        for (String line : baos.toString().split("\\R")) {
            String[] parts = line.split("=", 2);

            if (parts.length != 2) {
                continue;
            }

            String root = parts[0].trim();

            if (!root.equals("x1") && !root.equals("x2")) { continue; }

            double value = Double.parseDouble(parts[1].trim());
            if (parts[0].trim().equals("x1")) {
                x1FollowUp = value;
            } else if (parts[0].trim().equals("x2")) {
                x2FollowUp = value;
            }
        }

        System.setIn(old);
        System.setOut(oldOut);

        assertEquals(x1Seed, x1FollowUp);
        assertEquals(x2Seed, x2FollowUp);

    }


    /*
     * Testing for a changing relation:
     * The seed is the triplet values of a, b, and c, where b is a negative
     * integer, which results in two valid roots s1 and s2 after passing the
     * seed into main().
     * The follow-up requires a shift n, where n is a constant.
     * The follow-up input a', b', and c' is derived from the seed where
     * a' = a
     * b' = (2 * a * n) + b
     * c' = c + (b * n) + (a * n * n)
     * Passing a', b' and c' into main() yields f1 and f2 such that f1 < s1 - n
     * and f2 = s2 - n.
     */
    @Test
    void testMetamorphicXShift() {

        double aSeed = 1;
        double bSeed = -4;
        double cSeed = 3;

        String aSeedStr = String.valueOf(aSeed);
        String bSeedStr = String.valueOf(bSeed);
        String cSeedStr = String.valueOf(cSeed);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(baos);
        InputStream old = System.in;
        PrintStream oldOut = System.out;

        try {

            String mainStringArgs = String.join(
                System.lineSeparator(), aSeedStr, bSeedStr, cSeedStr, "quit", ""
            );

            ByteArrayInputStream baisSeed = new ByteArrayInputStream(
                mainStringArgs.getBytes(StandardCharsets.UTF_8)
            );

            System.setIn(baisSeed);
            System.setOut(printStream);

            Quadratic.main(new String[0]);
            printStream.flush();

            double x1Seed = Double.NaN;
            double x2Seed = Double.NaN;

            // this needs to be slightly different from the
            for (String line : baos.toString().split("\\R")) {
                String[] parts = line.split("=", 2);

                if (parts.length != 2) {
                    continue;
                }

                String root = parts[0].trim();

                if (!root.equals("x1") && !root.equals("x2")) { continue; }

                double value = Double.parseDouble(parts[1].trim());
                if (parts[0].trim().equals("x1")) {
                    x1Seed = value;
                } else if (parts[0].trim().equals("x2")) {
                    x2Seed = value;
                }
            }

            baos.reset();

            // followup.
            double shift = 4;

            double aFollow = aSeed;
            double bFollow = (2 * aSeed * shift) + bSeed;
            double cFollow = cSeed + ((shift * bSeed) + (shift * shift*aSeed));

            String aFollowStr = String.valueOf(aFollow);
            String bFollowStr = String.valueOf(bFollow);
            String cFollowStr = String.valueOf(cFollow);

            String mainFollowUpArgs = String.join(
                System.lineSeparator(),
                aFollowStr, bFollowStr, cFollowStr, "quit", ""
            );

            ByteArrayInputStream baisFollowUp = new ByteArrayInputStream(
                mainFollowUpArgs.getBytes(StandardCharsets.UTF_8)
            );

            System.setIn(baisFollowUp);

            Quadratic.main(new String[0]);
            printStream.flush();

            double x1FollowUp = Double.NaN;
            double x2FollowUp = Double.NaN;

            for (String line : baos.toString().split("\\R")) {
                String[] parts = line.split("=", 2);

                if (parts.length != 2) {
                    continue;
                }

                String root = parts[0].trim();

                if (!root.equals("x1") && !root.equals("x2")) { continue; }

                double value = Double.parseDouble(parts[1].trim());
                if (parts[0].trim().equals("x1")) {
                    x1FollowUp = value;
                } else if (parts[0].trim().equals("x2")) {
                    x2FollowUp = value;
                }
            }

            double[] seedResults = {x1Seed, x2Seed};
            double[] followUpResults = {x1FollowUp, x2FollowUp};

            // we need to sort the results because due to the solveQuadratic
            // method, there isn't a specific ordering (so to speak)
            // with regards to which root is labeled x1 or x2. So to check if
            // a root has "shifted" decreased or increased by our shift
            // we must
            Arrays.sort(seedResults);
            Arrays.sort(followUpResults);

            assertEquals((seedResults[0] - shift), followUpResults[0]);
            assertEquals(seedResults[1] - shift, followUpResults[1]);

        } finally {

            System.setIn(old);
            System.setOut(oldOut);
        }
    }
}
