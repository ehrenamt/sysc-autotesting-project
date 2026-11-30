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


public class DateHelperCategoryPartitionTest {

    // -------------------------------------------------------------------------
    //                          Combinatorial Tests
    // -------------------------------------------------------------------------

    // These are all the tests for combinatorial testing; we could not target
    // methods with 0 parameters with combinatorial testing. There are no
    // combinations to test, and including tests on methods with 0 parameters
    // could be classified as  
    // class
    // This leaves out the following methds:
    // - getTodayWithTime()
    // - getToday()
    // - getTomorrow()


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



}
