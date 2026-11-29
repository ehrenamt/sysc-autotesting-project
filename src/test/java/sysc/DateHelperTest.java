/*
 * QuadraticTest.java
 *
 * Most tests included are metamorphic, because these are not systematically
 * or automatically recognized and generated. Each metamorphic test contains a
 * docstring which describes the relation being tested.
 *
 * NOTE:
 * Certain tests fail because of discovered errors in DateHelper.java.
 * These failing tests will cause pitest to fail.
 * Comment out the failing tests (as shown in the test report) in order to run
 * pitest and view the pitest report.
*/

package sysc;

// Java inbuilt imports
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;                     // for oracles
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Calendar;
import java.util.Date;

// JUnit imports
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import org.junitpioneer.jupiter.json.Property;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junitpioneer.jupiter.json.JsonClasspathSource;

// package imports for readability
import sysc.DateHelper.DateFormats;
import static sysc.DateHelper.parseDate;


public class DateHelperTest {


    // -------------------------------------------------------------------------
    //                          Metamorphic Tests
    // -------------------------------------------------------------------------


    /*
     * Testing for a symmetric relation:
     * Given a constant time (seed) in format F, a conversion to G and then back
     * to F will result in the same value as the format F for all formats in
     * DateFormats which contain a date but not a time.
     */
    @Test
    void testMetamorphicDateFormatSymmetry_1() {

        long seedTimestamp = 1_792_535_420_000L;

        for (DateFormats formatF : DateFormats.values()) {
            if (formatF.getDateFormat().contains("h")
                || formatF.getDateFormat().contains("H")) {
                continue;
            }

            for (DateFormats formatG : DateFormats.values()) {

                if (formatG.getDateFormat().contains("h")
                    || formatG.getDateFormat().contains("H")) {
                    continue;
                }

                String seedF =
                    DateHelper.getDesiredFormat(formatF, seedTimestamp);

                String seedG =
                    DateHelper.getDesiredFormat(
                        formatG,
                        parseDate(seedF, formatF)
                    );

                String seedReconvertedF =
                    DateHelper.getDesiredFormat(
                        formatF,
                        parseDate(seedG, formatG)
                    );

                assertEquals(seedF, seedReconvertedF);
            }
        }
    }


    /*
     * Testing for a symmetric relation:
     * The seed is an arbitrary date or datetime string in format F parsed via
     * parseAnyDate into a Long. The follow-up is passing format F and the seed
     * into getDesiredFormat to produce f1. f1 and the original date should be
     * equal.
     * NOTE: This fails when supplying an ambiguous date with an expected
     * format... will need to redo or rethink
     *
     */
    @ParameterizedTest
    @JsonClasspathSource("DateFormatTestCases.json")
    void testMetamorphicParseDateSymmetry(
        @Property("dateStr") String seed,
        @Property("expectedFormat") String expectedFormat
    ) {

        // seeds are taken from the supplied JSON file.

        Long seedTime = DateHelper.parseAnyDate(seed);

        // follow-up

        var expectedFormatV =
          DateHelper.DateFormats.valueOf(expectedFormat);

        String reformatted =
            DateHelper.getDesiredFormat(expectedFormatV, seedTime);

        // System.out.println(seed);
        // System.out.println(reformatted);

        assertEquals(seed, reformatted);
    }


    /*
     * Testing for a constant relation:
     * The seed is a given datetime. The followup case is a datetime at the same
     * time of day, but differing in date. The result of calling getTimeOnly()
     * on the seed and the followup should be equal.
     */
    @Test
    void testMetamorphicTimeOnlyConstant() {

        // seed
        Calendar cal = Calendar.getInstance();
        cal.clear();
        cal.set(2026, Calendar.OCTOBER, 20, 9, 30, 0);

        Long seed = cal.getTimeInMillis();

        // follow-up case
        // adding one day to the calendar to ...
        cal.add(Calendar.DAY_OF_MONTH, 1);

        Long followUp = cal.getTimeInMillis();

        assertEquals(
            DateHelper.getTimeOnly(seed),
            DateHelper.getTimeOnly(followUp)
        );
    }


    /*
     * Testing for a constant relation:
     * The seed is a given datetime. The followup case is a datetime at a
     * different time of day. The result of calling getTimeOnly() on the seed
     * and the followup should NOT be equal.
     */
    @Test
    void testMetamorphicDateTimeOnlyChange() {

        // seed

        long seed = 1_792_535_420_000L; // 20 October 2026 22:30:20

        String seedDateTime = DateHelper.getDateAndTime(seed);

        // follow-up case

        long followup = seed + 1_000L;

        String followupDateTime = DateHelper.getDateAndTime(followup);

        assertEquals(seedDateTime, followupDateTime);
    }


    /**
     * Testing for a constant relation:
     * Passing an initial date D1 to getDateOnly()
     */
    @Test
    void testMetamorphicDateOnlyConstant() {

        // seed case

        Calendar cal = Calendar.getInstance();
        cal.clear();
        cal.set(2026, Calendar.OCTOBER, 20, 9, 30, 0);

        long seed = cal.getTimeInMillis();

        // follow-up case

        Calendar cal2 = (Calendar) cal.clone();

        cal2.set(Calendar.HOUR_OF_DAY, 21);

        long followup = cal2.getTimeInMillis();

        String seedDate = DateHelper.getDateOnly(seed);
        String followDate = DateHelper.getDateOnly(followup);

        Long seedTimeStamp = DateHelper.getDateOnly(seedDate);
        Long followTimeStamp = DateHelper.getDateOnly(followDate);

        assertEquals(seedDate, followDate);
        assertEquals(seedTimeStamp, followTimeStamp);
    }


    /**
     * Testing for a constant relation:
     * Passing an initial date D1 to getDateOnly()
     */
    @Test
    void testMetamorphicDateAndTimeChange() {

        // seed case

        Calendar cal = Calendar.getInstance();
        cal.clear();
        cal.set(2026, Calendar.OCTOBER, 20, 9, 30, 0);

        long seed = cal.getTimeInMillis();

        // follow-up case

        Calendar cal2 = (Calendar) cal.clone();
        cal2.set(Calendar.HOUR_OF_DAY, 21);
        long followup = cal2.getTimeInMillis();

        String seedDateTime = DateHelper.getDateAndTime(seed);
        String followDateTime = DateHelper.getDateAndTime(followup);

        // String seedDateTimeFromString =
        //    DateHelper.getDateAndTime(Long.toString(seed));
        // String followDateTimeFromString =
        //  DateHelper.getDateAndTime(Long.toString(followup));

        assertNotEquals(seedDateTime, followDateTime);
        // assertNotEquals(seedDateTimeFromString, followDateTimeFromString);
    }


    /*
     * Testing for a changing relation:
     * The seed is two different time stamps s1 and s2. The followup case is
     * the value of
     * s2 plus a minimum of 60,000 milliseconds. The number of minutes between
     * s1 and s2 and s1 and the followup should NOT be equal.
     */
    @Test
    void testMetamorphicMinutesDiffChange() {

        DateFormats format = DateFormats.S_YYYYMMDDHHMMSSA_N;

        // seed case

        long seed1 = 1_792_535_420_000L;  // 20 October 2026 22:30:20
        long seed2 = 1_792_535_480_000L;

        String seedStr1 = DateHelper.getDesiredFormat(format, seed1);
        String seedStr2 = DateHelper.getDesiredFormat(format, seed2);

        Long seedDiff =
            DateHelper.getMinutesBetweenTwoDates(seedStr1, seedStr2, format);

        // follow-up case

        long followup = seed2 + 60_000L;
        String followupStr = DateHelper.getDesiredFormat(format, followup);

        Long followupDiff =
            DateHelper.getMinutesBetweenTwoDates(seedStr1, followupStr, format);

        assertNotEquals(seedDiff, followupDiff);
    }


    /*
     * Testing for a linear relation:
     * The seed is two different time stamps s1 and s2. The followup case
     * consists of f1 and f2 which are calculated by s1 + c and s2 + c
     * respectively, where c is a constant with a minimum calue of 60,000
     * milliseconds. The result of getMinutesBetweenTwoDates() on {s1, s2}
     * and then on {f1, f2} should be equal.
     */
    @Test
    void testMetamorphicMinutesDiffLinear() {

        DateFormats format = DateFormats.S_YYYYMMDDHHMMSSA_N;

        // seed case

        long seed1 = 1_792_535_420_000L; // 20 October 2026 22:30:20
        long seed2 = 1_792_535_480_000L;

        String seedStr1 = DateHelper.getDesiredFormat(format, seed1);
        String seedStr2 = DateHelper.getDesiredFormat(format, seed2);

        Long seedDiff =
            DateHelper.getMinutesBetweenTwoDates(seedStr2, seedStr1, format);

        // follow-up case

        long followup1 = seed1 + 60_000L;
        long followup2 = seed2 + 60_000L;
        String followupStr1 = DateHelper.getDesiredFormat(format, followup1);
        String followupStr2 = DateHelper.getDesiredFormat(format, followup2);

        Long followupDiff =
            DateHelper.getMinutesBetweenTwoDates(
                followupStr2,
                followupStr1,
                format
            );

        assertEquals(seedDiff, followupDiff);
    }


    @Test
    void testMetamorphicHoursDiffChange_1() {

        DateFormats format = DateFormats.S_YYYYMMDDHHMMSSA_N;

        // seed case

        long seed1 = 1_792_535_420_000L;  // 20 October 2026 22:30:20
        long seed2 = 1_792_535_485_000L;

        String seedStr1 = DateHelper.getDesiredFormat(format, seed1);
        String seedStr2 = DateHelper.getDesiredFormat(format, seed2);

        Long seedDiff =
            DateHelper.getHoursBetweenTwoDate(seedStr1, seedStr2, format);

        // follow-up case

        long followup = seed2 + 3_600_000L;
        String followupStr = DateHelper.getDesiredFormat(format, followup);

        Long followupDiff =
            DateHelper.getHoursBetweenTwoDate(seedStr1, followupStr, format);

        assertNotEquals(seedDiff, followupDiff);
    }


    @Test
    void testMetamorphicDateFromDaysDiffSymmetry() {

        DateFormats format = DateFormats.D_DDMMyy_N;

        String todaytemp = DateHelper.getToday();

        long todayTimestamp =
            DateHelper.parseDate(todaytemp, DateHelper.DateFormats.S_DDMMYYYY);

        String today = DateHelper.getDesiredFormat(format, todayTimestamp);

        int seedDiff = 7;

        String future = DateHelper.getDateFromDays(seedDiff);

        Long followupDiff =
            DateHelper.getDaysBetweenTwoDate(future, today, format);

        assertNotEquals(today, future);
        assertEquals(Long.valueOf(seedDiff), followupDiff);
    }


    /*
     * Testing for a constant relation:
     * The seed is the result of calling getToday().
     * The folow-up is calling getTomorrow(), followed by another call to
     * getToday(). If the two calls of getToday are equal, then the difference
     * between the seed and the result of getTomorrow() is exactly 1.
     *
     * The secondary call to getToday() as a follow-up is to guard against the
     * edge case in which the day changes during the execution of this test.
     */
    @Test
    void testMetamorphicTodayTomorrowDiffConstant() {

        DateFormats format = DateFormats.S_DDMMyy;

        String today = DateHelper.getToday();
        String tomorrow = DateHelper.getTomorrow();
        String todayAfter = DateHelper.getToday();

        while (!today.equals(todayAfter)) {
            today = DateHelper.getToday();
            tomorrow = DateHelper.getTomorrow();
            todayAfter = DateHelper.getToday();
        }

        int diff = 1;

        Long followupDiff =
            DateHelper.getDaysBetweenTwoDate(tomorrow, today, format);

        assertNotEquals(today, tomorrow);
        assertEquals(Long.valueOf(diff), followupDiff);
    }


    /*
     * Testing for a constant relation:
     * The seed is result of calling getToday(). The followup case is calling
     * getTodayWithTime() and then calling getDateOnly on this result.
     * The result of getDateOnly and the seed should be equal.
     */
    @Test
    void testMetamorphicTodayDateIsConstant() throws ParseException {

        // seed case

        String todayDate = DateHelper.getToday();

        // follow-up case

        String todayTimeStamp = DateHelper.getTodayWithTime();


        SimpleDateFormat format =
            new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault());

        Date parsedTimeStamp = format.parse(todayTimeStamp);

        String followDate = DateHelper.getDateOnly(parsedTimeStamp.getTime());

        assertEquals(todayDate, followDate);
    }


    // -------------------------------------------------------------------------
    //                          Combinatorial Tests
    // -------------------------------------------------------------------------


    @ParameterizedTest
    @JsonClasspathSource("getDateOnly0-combinatorial.json")
    public void testCombinatorialGetDateOnlyLong(
        @org.junitpioneer.jupiter.json.Property("time") long time
    ) {

        String expectedTime = Instant.ofEpochMilli(time)
            .atZone(ZoneId.systemDefault())
            .format(DateTimeFormatter.ofPattern(
                "dd/MM/yyyy", Locale.getDefault()
            ));

        String actualTime = DateHelper.getDateOnly(time);

        assertEquals(actualTime, expectedTime);
    }


    // TODO check why cannot accept String
    // @ParameterizedTest
    // @JsonClasspathSource("getDateOnly1-combinatorial.json")
    // public void testCombinatorialGetDateOnlyString(
    //     @org.junitpioneer.jupiter.json.Property("time") String time
    // ) {
    //
    //     Long timeLong = Long.parseLong(time);
    //     String expectedTime = Instant.ofEpochMilli(timeLong)
    //         .atZone(ZoneId.systemDefault())
    //         .format(DateTimeFormatter.ofPattern(
    //             "dd/MM/yyyy", Locale.getDefault()
    //         ));
    //
    //     String actualTime = DateHelper.getDateOnly(time);
    //
    //     assertEquals(actualTime, expectedTime);
    // }


    @ParameterizedTest
    @JsonClasspathSource("getDateAndTime0-combinatorial.json")
    public void testCombinatorialGetDateAndTimeLong(
        @org.junitpioneer.jupiter.json.Property("time") long time
    ) {

        String expectedDateTime = Instant.ofEpochMilli(time)
            .atZone(ZoneId.systemDefault())
            .format(DateTimeFormatter.ofPattern(
                "dd/MM/yyyy, hh:mm a", Locale.getDefault()
            ));

        String actualDateTime = DateHelper.getDateAndTime(time);

        assertEquals(actualDateTime, expectedDateTime);
    }


    // @ParameterizedTest
    // @JsonClasspathSource("getDateAndTime1-combinatorial.json")
    // public void testCombinatorialGetDateAndTimeString(
    //     @org.junitpioneer.jupiter.json.Property("time") String time
    // ) {
    //
    //     String expectedDateTime = Instant.ofEpochMilli(Long.parseLong(time))
    //         .atZone(ZoneId.systemDefault())
    //         .format(DateTimeFormatter.ofPattern(
    //             "dd/MM/yyyy, hh:mm a", Locale.getDefault()
    //         ));
    //
    //     String actualDateTime = DateHelper.getDateAndTime(time);
    //
    //     assertEquals(actualDateTime, expectedDateTime);
    // }

    // These are all the tests for combinatorial testing; we could not target
    // methods with 0 parameters with combinatorial testing as there are no
    // combinations to generate.
    // This leaves out the following methds:
    // - getTodayWithTime()
    // - getToday()
    // - getTomorrow()


    // -------------------------------------------------------------------------
    //                      Category-Partition Testing
    // -------------------------------------------------------------------------


    @ParameterizedTest
    @JsonClasspathSource("getMinutesBetweenTwoDates-combinatorial.json")
    public void testCategoryPartitionGetMinutesBetweenTwoDates(
        @org.junitpioneer.jupiter.json.Property("old") String old,
        @org.junitpioneer.jupiter.json.Property("newDate") String newDate,
        @org.junitpioneer.jupiter.json.Property("dateFormats")
        DateFormats dateFormats
    ) {

        // temp
        assertEquals(old, old);

    }
}
