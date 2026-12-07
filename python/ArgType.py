"""
AI statement: No AI was used in this file.
--------------------------------------------------------------------------------
ArgType.py

As stated in the report, these are custom types that are meant to reflect
both the actual Java type (long, Long, String, DateFormats) as well as the
expected type or format of the value in order to select the appropriate
set of values (category blocks) for each argument. This applies to both
generating combinatorial test cases and category-partition test cases.

The reason for this is the Java values alone do not accurately indicate
what are expected input types in DateHelper. For example, a String can be
partitioned into three blocks: an empty String, a String with a single
element, and a String with more than one element. These blocks, however,
are completely useless for DateHelper; we are more interested in the
behaviour based on whether the string is formated correctly or not.
Without special types we would end up using these naive String blocks
where no inputs are valid. ArgType allows us generate targeted values for
combinatorial and category=partiton cases.

-   DATEFORMATS is all formats in DateHelper.DateFormats
-   DATESTR is a datestring in all formats in DateHelper.DateFormats
-   DATETIMESTR is a String specifically expected to be in a DateTimeFormat
    i.e. 20/06/2011
-   DATEFORMATSPARSEABLE contains only the formats which can be parsed into
    a UNIX timestamp and then converted into its original format exactly.
    Not all DateFormats meet this criterion, due to certain groups of
    DateFormats being indiscernible. However, some methods depend on this
    behaviour when testing (to produce oracles) which necessitates a
    separate "type" or different "blocks" in the context of
    category-partition testing.
-   DATEONLYSTRPARSEABLE are parseable datestrings which only have dates and
    no time portion.
-   LONGSTR refers to a "long-as-a-string" data type exclusively for the
    DateHelper methods, to indicate the data type semantically should be a
    long, but is actually a String.
-   INT is Java's basic int type, used for DateHelper.numOfDays only.
--------------------------------------------------------------------------------
"""
# Python standard library imports
from enum import Enum

class ArgType(str, Enum):

    DATEFORMATS = "DateFormats"
    DATEONLYSTRPARSEABLE = "DateOnlyStrParseable"
    DATESTR = "DateStr"
    DATESTRPARSEABLE = "DateStrParseable"
    DATETIMEFORMATSPARSEABLE = "DateTimeFormatsParseable"
    DOUBLE = "Double"
    DOUBLESTR = "DoubleString"
    LONG = "long"
    LONGSTR = "longStr"
    INT = "int"
