/*
 * DateHelperCombinatorialTest.java
 *
*/

package sysc;

// Java inbuilt imports
import java.io.ByteArrayOutputStream;           // examining std error
import java.io.PrintStream;                     // examining std error
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.time.Instant;
import java.time.LocalDate;                     // for oracles
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

// JUnit imports
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junitpioneer.jupiter.json.Property;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junitpioneer.jupiter.json.JsonClasspathSource;

// package imports for readability
import sysc.DateHelper.DateFormats;
import static sysc.DateHelper.parseDate;


public class DateHelperCombinatorialTest {


    private static final Map<String, String> formatToString = Map.ofEntries(
        Map.entry("D_YYMMDD", "25-10-20"),
        Map.entry("D_DDMMyy", "20-10-25"),
        Map.entry("D_YYMMDD_N", "25-Oct-20"),
        Map.entry("D_DDMMyy_N", "20-Oct-25"),
        Map.entry("D_YYMMDDHHMMA_N", "25-Oct-20, 12:00AM"),
        Map.entry("D_DDMMyyHHMMA_N", "20-Oct-25, 12:00AM"),
        Map.entry("S_YYMMDD", "25/10/20"),
        Map.entry("S_DDMMyy", "20/10/25"),
        Map.entry("S_YYMMDDHHMMA", "25/10/20, 12:00AM"),
        Map.entry("S_DDMMyyHHMMA", "20/10/25, 12:00AM"),
        Map.entry("S_YYMMDDHHMMA_N", "25/Oct/20, 12:00AM"),
        Map.entry("S_DDMMyyHHMMA_N", "20/Oct/25, 12:00AM"),
        Map.entry("D_YYYYMMDD", "2025-10-20"),
        Map.entry("D_DDMMYYYY", "20-10-2025"),
        Map.entry("D_YYYYMMDDHHMMA", "2025-10-20, 12:00AM"),
        Map.entry("D_DDMMYYYYHHMMA", "20-10-2025, 12:00AM"),
        Map.entry("D_YYYYMMDD_N", "2025-Oct-20"),
        Map.entry("D_DDMMYYYY_N", "20-Oct-2025"),
        Map.entry("D_YYYYMMDDHHMMA_N", "2025-Oct-20, 12:00AM"),
        Map.entry("D_DDMMYYYYHHMMA_N", "20-Oct-2025, 12:00AM"),
        Map.entry("S_YYYYMMDD", "2025/10/20"),
        Map.entry("S_DDMMYYYY", "20/10/2025"),
        Map.entry("S_YYYYMMDDHHMMA", "2025/10/20, 12:00AM"),
        Map.entry("S_DDMMYYYYHHMMA", "20/10/2025, 12:00AM"),
        Map.entry("S_YYYYMMDDHHMMA_N", "2025/Oct/20, 12:00AM"),
        Map.entry("S_DDMMYYYYHHMMA_N", "20/Oct/2025, 12:00AM"),
        Map.entry("D_YYMMDDHHMMSSA_N", "25-Oct-20, 12:00:00AM"),
        Map.entry("D_DDMMyyHHMMSSA_N", "20-Oct-25, 12:00:00AM"),
        Map.entry("S_YYMMDDHHMMSSA", "25/10/20, 12:00:00AM"),
        Map.entry("S_DDMMyyHHMMSSA", "20/10/25, 12:00:00AM"),
        Map.entry("S_YYMMDDHHMMSSA_N", "25/Oct/20, 12:00:00AM"),
        Map.entry("S_DDMMyyHHMMSSA_N", "20/Oct/25, 12:00:00AM"),
        Map.entry("D_YYYYMMDDHHMMSSA", "2025-10-20, 12:00:00AM"),
        Map.entry("D_DDMMYYYYHHMMSSA", "20-10-2025, 12:00:00AM"),
        Map.entry("D_YYYYMMDDHHMMSSA_N", "2025-Oct-20, 12:00:00AM"),
        Map.entry("D_DDMMYYYYHHMMSSA_N", "20-Oct-2025, 12:00:00AM"),
        Map.entry("S_YYYYMMDDHHMMSSA", "2025/10/20, 12:00:00AM"),
        Map.entry("S_DDMMYYYYHHMMSSA", "20/10/2025, 12:00:00AM"),
        Map.entry("S_YYYYMMDDHHMMSSA_N", "2025/Oct/20, 12:00:00AM"),
        Map.entry("S_DDMMYYYYHHMMSSA_N", "20/Oct/2025, 12:00:00AM"),
        Map.entry("HHMMA", "12:00AM"),
        Map.entry("HHMM", "12:00"),
        Map.entry("HHMMSSA", "12:00:00AM"),
        Map.entry("HHMMSS", "12:00:00")
    );

    private static final Map<String, String> stringToFormat = Map.ofEntries(
        Map.entry("25-10-20", "D_YYMMDD"),
        Map.entry("20-10-25", "D_DDMMyy"),
        Map.entry("25-Oct-20", "D_YYMMDD_N"),
        Map.entry("20-Oct-25", "D_DDMMyy_N"),
        Map.entry("25-Oct-20, 12:00AM", "D_YYMMDDHHMMA_N"),
        Map.entry("20-Oct-25, 12:00AM", "D_DDMMyyHHMMA_N"),
        Map.entry("25/10/20", "S_YYMMDD"),
        Map.entry("20/10/25", "S_DDMMyy"),
        Map.entry("25/10/20, 12:00AM", "S_YYMMDDHHMMA"),
        Map.entry("20/10/25, 12:00AM", "S_DDMMyyHHMMA"),
        Map.entry("25/Oct/20, 12:00AM", "S_YYMMDDHHMMA_N"),
        Map.entry("20/Oct/25, 12:00AM", "S_DDMMyyHHMMA_N"),
        Map.entry("2025-10-20", "D_YYYYMMDD"),
        Map.entry("20-10-2025", "D_DDMMYYYY"),
        Map.entry("2025-10-20, 12:00AM", "D_YYYYMMDDHHMMA"),
        Map.entry("20-10-2025, 12:00AM", "D_DDMMYYYYHHMMA"),
        Map.entry("2025-Oct-20", "D_YYYYMMDD_N"),
        Map.entry("20-Oct-2025", "D_DDMMYYYY_N"),
        Map.entry("2025-Oct-20, 12:00AM", "D_YYYYMMDDHHMMA_N"),
        Map.entry("20-Oct-2025, 12:00AM", "D_DDMMYYYYHHMMA_N"),
        Map.entry("2025/10/20", "S_YYYYMMDD"),
        Map.entry("20/10/2025", "S_DDMMYYYY"),
        Map.entry("2025/10/20, 12:00AM", "S_YYYYMMDDHHMMA"),
        Map.entry("20/10/2025, 12:00AM", "S_DDMMYYYYHHMMA"),
        Map.entry("2025/Oct/20, 12:00AM", "S_YYYYMMDDHHMMA_N"),
        Map.entry("20/Oct/2025, 12:00AM", "S_DDMMYYYYHHMMA_N"),
        Map.entry("25-Oct-20, 12:00:00AM", "D_YYMMDDHHMMSSA_N"),
        Map.entry("20-Oct-25, 12:00:00AM", "D_DDMMyyHHMMSSA_N"),
        Map.entry("25/10/20, 12:00:00AM", "S_YYMMDDHHMMSSA"),
        Map.entry("20/10/25, 12:00:00AM", "S_DDMMyyHHMMSSA"),
        Map.entry("25/Oct/20, 12:00:00AM", "S_YYMMDDHHMMSSA_N"),
        Map.entry("20/Oct/25, 12:00:00AM", "S_DDMMyyHHMMSSA_N"),
        Map.entry("2025-10-20, 12:00:00AM", "D_YYYYMMDDHHMMSSA"),
        Map.entry("20-10-2025, 12:00:00AM", "D_DDMMYYYYHHMMSSA"),
        Map.entry("2025-Oct-20, 12:00:00AM", "D_YYYYMMDDHHMMSSA_N"),
        Map.entry("20-Oct-2025, 12:00:00AM", "D_DDMMYYYYHHMMSSA_N"),
        Map.entry("2025/10/20, 12:00:00AM", "S_YYYYMMDDHHMMSSA"),
        Map.entry("20/10/2025, 12:00:00AM", "S_DDMMYYYYHHMMSSA"),
        Map.entry("2025/Oct/20, 12:00:00AM", "S_YYYYMMDDHHMMSSA_N"),
        Map.entry("20/Oct/2025, 12:00:00AM", "S_DDMMYYYYHHMMSSA_N"),
        Map.entry("12:00AM", "HHMMA"),
        Map.entry("12:00", "HHMM"),
        Map.entry("12:00:00AM", "HHMMSSA"),
        Map.entry("12:00:00", "HHMMSS")
    );


    private static final Map<String, DateFormats> stringToFormatObj = Map.ofEntries(
        Map.entry("25-10-20", DateFormats.D_YYMMDD),
        Map.entry("20-10-25", DateFormats.D_DDMMyy),
        Map.entry("25-Oct-20", DateFormats.D_YYMMDD_N),
        Map.entry("20-Oct-25", DateFormats.D_DDMMyy_N),
        Map.entry("25-Oct-20, 12:00AM", DateFormats.D_YYMMDDHHMMA_N),
        Map.entry("20-Oct-25, 12:00AM", DateFormats.D_DDMMyyHHMMA_N),
        Map.entry("25/10/20", DateFormats.S_YYMMDD),
        Map.entry("20/10/25", DateFormats.S_DDMMyy),
        Map.entry("25/10/20, 12:00AM", DateFormats.S_YYMMDDHHMMA),
        Map.entry("20/10/25, 12:00AM", DateFormats.S_DDMMyyHHMMA),
        Map.entry("25/Oct/20, 12:00AM", DateFormats.S_YYMMDDHHMMA_N),
        Map.entry("20/Oct/25, 12:00AM", DateFormats.S_DDMMyyHHMMA_N),
        Map.entry("2025-10-20", DateFormats.D_YYYYMMDD),
        Map.entry("20-10-2025", DateFormats.D_DDMMYYYY),
        Map.entry("2025-10-20, 12:00AM", DateFormats.D_YYYYMMDDHHMMA),
        Map.entry("20-10-2025, 12:00AM", DateFormats.D_DDMMYYYYHHMMA),
        Map.entry("2025-Oct-20", DateFormats.D_YYYYMMDD_N),
        Map.entry("20-Oct-2025", DateFormats.D_DDMMYYYY_N),
        Map.entry("2025-Oct-20, 12:00AM", DateFormats.D_YYYYMMDDHHMMA_N),
        Map.entry("20-Oct-2025, 12:00AM", DateFormats.D_DDMMYYYYHHMMA_N),
        Map.entry("2025/10/20", DateFormats.S_YYYYMMDD),
        Map.entry("20/10/2025", DateFormats.S_DDMMYYYY),
        Map.entry("2025/10/20, 12:00AM", DateFormats.S_YYYYMMDDHHMMA),
        Map.entry("20/10/2025, 12:00AM", DateFormats.S_DDMMYYYYHHMMA),
        Map.entry("2025/Oct/20, 12:00AM", DateFormats.S_YYYYMMDDHHMMA_N),
        Map.entry("20/Oct/2025, 12:00AM", DateFormats.S_DDMMYYYYHHMMA_N),
        Map.entry("25-Oct-20, 12:00:00AM", DateFormats.D_YYMMDDHHMMSSA_N),
        Map.entry("20-Oct-25, 12:00:00AM", DateFormats.D_DDMMyyHHMMSSA_N),
        Map.entry("25/10/20, 12:00:00AM", DateFormats.S_YYMMDDHHMMSSA),
        Map.entry("20/10/25, 12:00:00AM", DateFormats.S_DDMMyyHHMMSSA),
        Map.entry("25/Oct/20, 12:00:00AM", DateFormats.S_YYMMDDHHMMSSA_N),
        Map.entry("20/Oct/25, 12:00:00AM", DateFormats.S_DDMMyyHHMMSSA_N),
        Map.entry("2025-10-20, 12:00:00AM", DateFormats.D_YYYYMMDDHHMMSSA),
        Map.entry("20-10-2025, 12:00:00AM", DateFormats.D_DDMMYYYYHHMMSSA),
        Map.entry("2025-Oct-20, 12:00:00AM", DateFormats.D_YYYYMMDDHHMMSSA_N),
        Map.entry("20-Oct-2025, 12:00:00AM", DateFormats.D_DDMMYYYYHHMMSSA_N),
        Map.entry("2025/10/20, 12:00:00AM", DateFormats.S_YYYYMMDDHHMMSSA),
        Map.entry("20/10/2025, 12:00:00AM", DateFormats.S_DDMMYYYYHHMMSSA),
        Map.entry("2025/Oct/20, 12:00:00AM", DateFormats.S_YYYYMMDDHHMMSSA_N),
        Map.entry("20/Oct/2025, 12:00:00AM", DateFormats.S_DDMMYYYYHHMMSSA_N),
        Map.entry("12:00AM", DateFormats.HHMMA),
        Map.entry("12:00", DateFormats.HHMM),
        Map.entry("12:00:00AM", DateFormats.HHMMSSA),
        Map.entry("12:00:00", DateFormats.HHMMSS)
    );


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

    /*
     * Expect full test failure, due to errors in DateHelper.
     * getDateOnly(String time) is meant to be a string overload of
     * getDateOnly(long time), however it would only work if what is passed
     * as a String is in the format dd/MM/yyyy. The docstring clearly states
     * this is the expected output (a date string), not the input. Logically it
     * is redundant to extract the date from a date string, because the
     * function can simply return the input. This is where we discover an error.
    */
    @ParameterizedTest
    @JsonClasspathSource("getDateOnlyString-combinatorial.json")
    public void testCombinatorialGetDateOnlyString(
        @org.junitpioneer.jupiter.json.Property("time") String time
    ) {

        long actualDate = DateHelper.getDateOnly(time);

        Long timeLong = Long.parseLong(time);

        String expectedDate = Instant.ofEpochMilli(timeLong)
            .atZone(ZoneId.systemDefault())
            .format(DateTimeFormatter.ofPattern(
                "dd/MM/yyyy", Locale.getDefault()
            ));

        assertEquals(expectedDate, String.valueOf(actualDate));
    }


    // If the given implementation in getDateOnly(String time) is correct,
    // then the appropriate test would look something like this.
    // @ParameterizedTest
    // @JsonClasspathSource("getDateOnlyString-combinatorial.json")
    // public void testCombinatorialGetDateOnlyString(
    //     @org.junitpioneer.jupiter.json.Property("time") String time
    // ) {
    //
    //     long expectedTime = LocalDate.parse(time, DateTimeFormatter.ofPattern(
    //         "dd/MM/yyyy", Locale.getDefault()))
    //         .atStartOfDay(ZoneId.systemDefault())
    //         .toInstant()
    //         .toEpochMilli();
    //
    //     System.out.println(expectedTime);
    //
    //     long actualTime = DateHelper.getDateOnly(time);
    //
    //     assertEquals(expectedTime, actualTime);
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

        assertEquals(expectedDateTime, actualDateTime);
    }

    /*
     * Expect full test failure, due to errors in DateHelper.
     */
    @ParameterizedTest
    @JsonClasspathSource("getDateAndTimeString-combinatorial.json")
    public void testCombinatorialGetDateAndTimeString(
        @org.junitpioneer.jupiter.json.Property("time") String time
    ) {

        String expectedDateTime = Instant.ofEpochMilli(Long.parseLong(time))
            .atZone(ZoneId.systemDefault())
            .format(DateTimeFormatter.ofPattern(
                "dd/MM/yyyy, hh:mm a", Locale.getDefault()
            ));

        String actualDateTime = DateHelper.getDateAndTime(time);

        assertEquals(actualDateTime, expectedDateTime);
    }

    @ParameterizedTest
    @JsonClasspathSource("getTimeOnly-combinatorial.json")
    public void testCombinatorialGetTimeOnly(
        @org.junitpioneer.jupiter.json.Property("time") long time
    ) {

        String expectedTime = Instant.ofEpochMilli(time)
            .atZone(ZoneId.systemDefault())
            .format(DateTimeFormatter.ofPattern(
                "hh:mm a", Locale.getDefault()
            ));

        String actualTime = DateHelper.getTimeOnly(time);

        assertEquals(expectedTime, actualTime);
    }

    @ParameterizedTest
    @JsonClasspathSource("getDateFromDays-combinatorial.json")
    public void testCombinatorialGetDateFromDays(
        @org.junitpioneer.jupiter.json.Property("numOfDays") int numOfDays
    ) {

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, numOfDays);

        String expectedDate = Instant.ofEpochMilli(cal.getTimeInMillis())
            .atZone(ZoneId.systemDefault())
            .format(DateTimeFormatter.ofPattern(
                "dd-MMM-yy", Locale.getDefault()
            ));

        String actualDate = DateHelper.getDateFromDays(numOfDays);

        assertEquals(expectedDate, actualDate);
    }

    @ParameterizedTest
    @JsonClasspathSource("parseDate-combinatorial.json")
    public void testCombinatorialParseDate(
        @org.junitpioneer.jupiter.json.Property("date") String date
    ) {
        if (!date.equals("NODATE")) {

            // String correctF = formatToString.get(dateFormats.getDateFormat());
            DateFormats df = stringToFormatObj.get(date);
            // System.out.println(date);

            // System.out.println(df.getDateFormat());
            // Long expectedTS = 1_760_918_400_000L;
            Long expectedTS = 1_760_932_800_000L;
            Long actualTS = DateHelper.parseDate(date, df);

            assertEquals(expectedTS, actualTS);
        } else {

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream oldErr = System.err;

            PrintStream printStream = new PrintStream(baos);
            System.setErr(printStream);

            Long actualTS = DateHelper.parseDate(date, DateFormats.D_YYMMDD);

            printStream.flush();
            String output = baos.toString();
            System.setErr(oldErr);

            assertEquals(0L, actualTS);
            assertTrue(output.contains(
                "java.text.ParseException: Unparseable date:"
            ));
        }
    }

    /*
     * Expect partial test failure, due to errors in DateHelper.
     * This fails on some of the inputs because of how parseAnyDate only returns
     * the date formatted as the last format which passes the date.
     * This of course does not guarantee the date will be parsed as expected.
     * As uncovered during metamorphic tests, certain datestrings are parseable
     * into multiple formats corresponding to different dates when converted
     * back into a datestring; their timestamps are not equal.
    */
    @ParameterizedTest
    @JsonClasspathSource("parseAnyDate-combinatorial.json")
    public void testCombinatorialParseAnyDate(
        @org.junitpioneer.jupiter.json.Property("date") String date
    ) {

        long expectedTS = Long.MAX_VALUE;

        Long actualTS = DateHelper.parseAnyDate(date);

        try {

            String correctF = stringToFormatObj.get(date).getDateFormat();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                correctF, Locale.getDefault()
            );

            expectedTS = LocalDate.parse(date, formatter)
                .atStartOfDay(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli();

        } finally {
            String assertionStr = String.format(
                "TEST FRAME [Case: %s, Expected: %s | " +
                "Actual: %s]",
                date,
                String.valueOf(expectedTS),
                String.valueOf(actualTS)
            );

            assertEquals(expectedTS, actualTS, assertionStr);
        }
    }


    @ParameterizedTest
    @JsonClasspathSource("getDaysBetweenTwoDate-combinatorial.json")
    public void testCombinatorialGetDaysBetweenTwoDate(
        @org.junitpioneer.jupiter.json.Property("old") String old
    ) {
        if (!old.equals("NODATE")) {

            DateFormats formatObj = stringToFormatObj.get(old);
            String formatStr = formatObj.getDateFormat();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                formatStr, Locale.getDefault()
            );

            String newDate = LocalDate.parse(old, formatter).plusDays(1)
                .format(formatter);

            Long actualDiff =
                DateHelper.getDaysBetweenTwoDate(old, newDate, formatObj);
            Long expectedDiff = -1L;

            assertEquals(expectedDiff, actualDiff);
        } else {

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream oldErr = System.err;

            PrintStream printStream = new PrintStream(baos);
            System.setErr(printStream);

            Long actualDiff =
                DateHelper.getDaysBetweenTwoDate(old, old, DateFormats.D_YYMMDD);

            printStream.flush();
            String output = baos.toString();
            System.setErr(oldErr);

            assertNull(actualDiff);
            assertTrue(output.contains(
                "java.text.ParseException: Unparseable date:"
            ));
        }
    }


    @ParameterizedTest
    @JsonClasspathSource("getHoursBetweenTwoDate-combinatorial.json")
    public void testCombinatorialGetHoursBetweenTwoDate(
        @org.junitpioneer.jupiter.json.Property("old") String old
    ) {

        if (!old.equals("NODATE")) {

            Long expectedDiff = -48L;
            DateFormats formatObj = stringToFormatObj.get(old);
            String formatStr = formatObj.getDateFormat();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                formatStr, Locale.getDefault()
            );

            String newDate = LocalDate.parse(old, formatter).plusDays(2)
                .format(formatter);

            Long actualDiff =
                DateHelper.getHoursBetweenTwoDate(old, newDate, formatObj);

            assertEquals(expectedDiff, actualDiff);

        } else {

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream oldErr = System.err;

            PrintStream printStream = new PrintStream(baos);
            System.setErr(printStream);

            Long actualDiff =
                DateHelper.getHoursBetweenTwoDate(old, old, DateFormats.D_YYMMDD);

            printStream.flush();
            String output = baos.toString();
            System.setErr(oldErr);

            assertNull(actualDiff);
            assertTrue(output.contains(
                "java.text.ParseException: Unparseable date:"
            ));
        }
    }


    @ParameterizedTest
    @JsonClasspathSource("getMinutesBetweenTwoDate-combinatorial.json")
    public void testCombinatorialGetMinutessBetweenTwoDate(
        @org.junitpioneer.jupiter.json.Property("old") String old
    ) {

        if (!old.equals("NODATE")) {

            Long expectedDiff = -1440L;
            DateFormats formatObj = stringToFormatObj.get(old);
            String formatStr = formatObj.getDateFormat();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                formatStr, Locale.getDefault()
            );

            String newDate = LocalDate.parse(old, formatter).plusDays(1)
                .format(formatter);

            Long actualDiff =
                DateHelper.getMinutesBetweenTwoDates(old, newDate, formatObj);

            assertEquals(expectedDiff, actualDiff);

        } else {

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream oldErr = System.err;

            PrintStream printStream = new PrintStream(baos);
            System.setErr(printStream);

            Long actualDiff =
                DateHelper.getMinutesBetweenTwoDates(old, old, DateFormats.D_YYMMDD);

            printStream.flush();
            String output = baos.toString();
            System.setErr(oldErr);

            assertNull(actualDiff);
            assertTrue(output.contains(
                "java.text.ParseException: Unparseable date:"
            ));
        }
    }


    @ParameterizedTest
    @JsonClasspathSource("getDesiredFormat-combinatorial.json")
    public void testCombinatorialGetDesiredFormat(
        @org.junitpioneer.jupiter.json.Property("formats") DateFormats formats
    ) {

        String actualTime = DateHelper.getDesiredFormat(formats);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                formats.getDateFormat(),
                Locale.getDefault()
        );

        long currentTS = System.currentTimeMillis();
        String expectedTime = Instant.ofEpochMilli(currentTS)
            .atZone(ZoneId.systemDefault())
            .format(formatter);

        assertEquals(expectedTime, actualTime);
    }


    @ParameterizedTest
    @JsonClasspathSource("getDesiredFormatWithDate-combinatorial.json")
    public void testCombinatorialGetDesiredFormatWithDate(
        @org.junitpioneer.jupiter.json.Property("formats") DateFormats formats,
        @org.junitpioneer.jupiter.json.Property("date") long date

    ) {

        String actualTime = DateHelper.getDesiredFormat(formats, date);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                formats.getDateFormat(),
                Locale.getDefault()
        );

        String expectedTime = Instant.ofEpochMilli(date)
            .atZone(ZoneId.systemDefault())
            .format(formatter);

        assertEquals(expectedTime, actualTime);
    }


    @ParameterizedTest
    @JsonClasspathSource("prettifyDateLong-combinatorial.json")
    public void testCombinatorialPrettifyDateLong(
        @org.junitpioneer.jupiter.json.Property("timestamp") long timestamp
    ) {

        String actualDate = DateHelper.prettifyDate(timestamp);

        // oracle constructions
        LocalDate date = Instant.ofEpochMilli(timestamp)
            .atZone(ZoneId.systemDefault())
            .toLocalDate();

        SimpleDateFormat sdf;

        if (date.equals(LocalDate.now(ZoneId.systemDefault()))) {
            sdf = new SimpleDateFormat("hh:mm a", Locale.getDefault());
        } else {
            sdf = new SimpleDateFormat("dd MMM hh:mm a", Locale.getDefault());
        }

        String expectedDate = sdf.format(timestamp);

        String assertionStr = String.format(
            "Test frame [Case %s, Expected %s] | " +
            "Actual output %s",
            String.valueOf(timestamp),
            expectedDate,
            actualDate
        );

        assertEquals(expectedDate, actualDate, assertionStr);
    }


    @ParameterizedTest
    @JsonClasspathSource("prettifyDateString-combinatorial.json")
    public void testCombinatorialPrettifyDateString(
        @org.junitpioneer.jupiter.json.Property("timestamp") String timestamp
    ) {

        long timeLong = Long.parseLong(timestamp);
        String actualDate = DateHelper.prettifyDate(timestamp);

        // oracle constructions
        LocalDate date = Instant.ofEpochMilli(timeLong)
            .atZone(ZoneId.systemDefault())
            .toLocalDate();

        SimpleDateFormat sdf;

        if (date.equals(LocalDate.now(ZoneId.systemDefault()))) {
            sdf = new SimpleDateFormat("hh:mm a", Locale.getDefault());
        } else {
            sdf = new SimpleDateFormat("dd MMM hh:mm a", Locale.getDefault());
        }

        String expectedDate = sdf.format(timeLong);

        String assertionStr = String.format(
            "Test frame [Case %s, Expected %s] | " +
            "Actual output %s",
            timestamp,
            expectedDate,
            actualDate
        );

        assertEquals(expectedDate, actualDate, assertionStr);
    }

    // These are all the tests for combinatorial testing; we could not target
    // methods with 0 parameters with combinatorial testing as there are no
    // combinations to generate.
    // This leaves out the following methds:
    // - getTodayWithTime()
    // - getToday()
    // - getTomorrow()

}
