import time

# project imports
from ArgType import ArgType

FORMAT_TO_STR = {
    "D_YYMMDD": "25-10-20",
    "D_DDMMyy": "20-10-25",
    "D_YYMMDD_N": "25-Oct-20",
    "D_DDMMyy_N": "20-Oct-25",
    "D_YYMMDDHHMMA_N": "25-Oct-20, 12:00AM",
    "D_DDMMyyHHMMA_N": "20-Oct-25, 12:00AM",
    "S_YYMMDD": "25/10/20",
    "S_DDMMyy": "20/10/25",
    "S_YYMMDDHHMMA": "25/10/20, 12:00AM",
    "S_DDMMyyHHMMA": "20/10/25, 12:00AM",
    "S_YYMMDDHHMMA_N": "25/Oct/20, 12:00AM",
    "S_DDMMyyHHMMA_N": "20/Oct/25, 12:00AM",
    "D_YYYYMMDD": "2025-10-20",
    "D_DDMMYYYY": "20-10-2025",
    "D_YYYYMMDDHHMMA": "2025-10-20, 12:00AM",
    "D_DDMMYYYYHHMMA": "20-10-2025, 12:00AM",
    "D_YYYYMMDD_N": "2025-Oct-20",
    "D_DDMMYYYY_N": "20-Oct-2025",
    "D_YYYYMMDDHHMMA_N": "2025-Oct-20, 12:00AM",
    "D_DDMMYYYYHHMMA_N": "20-Oct-2025, 12:00AM",
    "S_YYYYMMDD": "2025/10/20",
    "S_DDMMYYYY": "20/10/2025",
    "S_YYYYMMDDHHMMA": "2025/10/20, 12:00AM",
    "S_DDMMYYYYHHMMA": "20/10/2025, 12:00AM",
    "S_YYYYMMDDHHMMA_N": "2025/Oct/20, 12:00AM",
    "S_DDMMYYYYHHMMA_N": "20/Oct/2025, 12:00AM",
    "D_YYMMDDHHMMSSA_N": "25-Oct-20, 12:00:00AM",
    "D_DDMMyyHHMMSSA_N": "20-Oct-25, 12:00:00AM",
    "S_YYMMDDHHMMSSA": "25/10/20, 12:00:00AM",
    "S_DDMMyyHHMMSSA": "20/10/25, 12:00:00AM",
    "S_YYMMDDHHMMSSA_N": "25/Oct/20, 12:00:00AM",
    "S_DDMMyyHHMMSSA_N": "20/Oct/25, 12:00:00AM",
    "D_YYYYMMDDHHMMSSA": "2025-10-20, 12:00:00AM",
    "D_DDMMYYYYHHMMSSA": "20-10-2025, 12:00:00AM",
    "D_YYYYMMDDHHMMSSA_N": "2025-Oct-20, 12:00:00AM",
    "D_DDMMYYYYHHMMSSA_N": "20-Oct-2025, 12:00:00AM",
    "S_YYYYMMDDHHMMSSA": "2025/10/20, 12:00:00AM",
    "S_DDMMYYYYHHMMSSA": "20/10/2025, 12:00:00AM",
    "S_YYYYMMDDHHMMSSA_N": "2025/Oct/20, 12:00:00AM",
    "S_DDMMYYYYHHMMSSA_N": "20/Oct/2025, 12:00:00AM",
    "HHMMA": "12:00AM",
    "HHMM": "12:00",
    "HHMMSSA": "12:00:00AM",
    "HHMMSS": "12:00:00",
}


def match_type(arg_t):

    test_cases = []

    match arg_t:

        case ArgType.DOUBLE:
            test_cases = [-10.0, 0.0 , 10.0]

        case ArgType.DOUBLESTR:
            test_cases = [
                "-10.0",
                 "0.0",
                  "10.0",
                  "invalid"
              ]

        case ArgType.INT:
            test_cases = [
                -5,
                0,
                20
              ]

        case ArgType.LONG:
            test_cases = [
                -1,
                0,
                1720875040000,
            ]

        case ArgType.LONGSTR:
            test_cases = [
                "-1",
                "0",
                "1720875040000",
                str(time.time_ns() // 1_000_000)
            ]

        case ArgType.DATESTRDEFAULTFORMAT:
            test_cases = [
                "29/02/2016",
                "01/01/2025",
                "31/12/2025"
            ]

        case ArgType.DATEFORMATS:
            test_cases = [
                "D_YYMMDD",
                "D_DDMMyy",
                "D_YYMMDD_N",
                "D_DDMMyy_N",
                "D_YYMMDDHHMMA_N",
                "D_DDMMyyHHMMA_N",
                "S_YYMMDD",
                "S_DDMMyy",
                "S_YYMMDDHHMMA",
                "S_DDMMyyHHMMA",
                "S_YYMMDDHHMMA_N",
                "S_DDMMyyHHMMA_N",
                "D_YYYYMMDD",
                "D_DDMMYYYY",
                "D_YYYYMMDDHHMMA",
                "D_DDMMYYYYHHMMA",
                "D_YYYYMMDD_N",
                "D_DDMMYYYY_N",
                "D_YYYYMMDDHHMMA_N",
                "D_DDMMYYYYHHMMA_N",
                "S_YYYYMMDD",
                "S_DDMMYYYY",
                "S_YYYYMMDDHHMMA",
                "S_DDMMYYYYHHMMA",
                "S_YYYYMMDDHHMMA_N",
                "S_DDMMYYYYHHMMA_N",
                "D_YYMMDDHHMMSSA_N",
                "D_DDMMyyHHMMSSA_N",
                "S_YYMMDDHHMMSSA",
                "S_DDMMyyHHMMSSA",
                "S_YYMMDDHHMMSSA_N",
                "S_DDMMyyHHMMSSA_N",
                "D_YYYYMMDDHHMMSSA",
                "D_DDMMYYYYHHMMSSA",
                "D_YYYYMMDDHHMMSSA_N",
                "D_DDMMYYYYHHMMSSA_N",
                "S_YYYYMMDDHHMMSSA",
                "S_DDMMYYYYHHMMSSA",
                "S_YYYYMMDDHHMMSSA_N",
                "S_DDMMYYYYHHMMSSA_N",
                "HHMMA",
                "HHMM",
                "HHMMSSA",
                "HHMMSS",
            ]

        case ArgType.DATETIMEFORMATSPARSEABLE:
            test_cases = [
                "D_DDMMyy",
                "S_DDMMyy",
                "D_DDMMyy_N",
                "D_DDMMyyHHMMA_N",
                "S_DDMMyyHHMMA",
                "S_DDMMyyHHMMA_N",
                "D_DDMMYYYY",
                "D_DDMMYYYYHHMMA",
                "D_DDMMYYYY_N",
                "D_DDMMYYYYHHMMA_N",
                "S_DDMMYYYY",
                "S_DDMMYYYYHHMMA",
                "S_DDMMYYYYHHMMA_N",
                "D_DDMMyyHHMMSSA_N",
                "S_DDMMyyHHMMSSA",
                "S_DDMMyyHHMMSSA_N",
                "D_DDMMYYYYHHMMSSA",
                "D_DDMMYYYYHHMMSSA_N",
                "S_DDMMYYYYHHMMSSA",
                "HHMMA",
                "HHMM",
                "HHMMSSA",
                "HHMMSS",
            ]

        case ArgType.DATESTRPARSEABLE:
            test_cases = [
                "20-10-25",
                "20/10/25",
                "20-Oct-25",
                "20-Oct-25, 12:00AM",
                "20/10/25, 12:00AM",
                "20/Oct/25, 12:00AM",
                "20-10-2025",
                "20-10-2025, 12:00AM",
                "20-Oct-2025",
                "20-Oct-2025, 12:00AM",
                "20/10/2025",
                "20/10/2025, 12:00AM",
                "20/Oct/2025, 12:00AM",
                "20-Oct-25, 12:00:00AM",
                "20/10/25, 12:00:00AM",
                "20/Oct/25, 12:00:00AM",
                "20-10-2025, 12:00:00AM",
                "20-Oct-2025, 12:00:00AM",
                "20/10/2025, 12:00:00AM",
            ]

        case ArgType.DATEONLYSTRPARSEABLE:
            test_cases = [
                "20-10-25",
                "20/10/25",
                "20-Oct-25",
                "20-10-2025",
                "20-Oct-2025",
                "20/10/2025",
                "NODATE"
            ]

        case ArgType.DATESTRPARSEABLE_ALT:
            test_cases = [
                "21-10-25",
                "21/10/25",
                "21-Oct-25",
                "21-Oct-25, 12:00AM",
                "21/10/25, 12:00AM",
                "21/Oct/25, 12:00AM",
                "21-10-2025",
                "21-10-2025, 12:00AM",
                "21-Oct-2025",
                "21-Oct-2025, 12:00AM",
                "21/10/2025",
                "21/10/2025, 12:00AM",
                "21/Oct/2025, 12:00AM",
                "21-Oct-25, 12:00:00AM",
                "21/10/25, 12:00:00AM",
                "21/Oct/25, 12:00:00AM",
                "21-10-2025, 12:00:00AM",
                "21-Oct-2025, 12:00:00AM",
                "21/10/2025, 12:00:00AM",
            ]

        case ArgType.DATECOMPONENTFORMAT:
            test_cases = [
                "D_YYMMDD",
                "D_DDMMyy",
                "D_YYMMDD_N",
                "D_DDMMyy_N",
                "D_YYMMDDHHMMA_N",
                "D_DDMMyyHHMMA_N",
                "S_YYMMDD",
                "S_DDMMyy",
                "S_YYMMDDHHMMA",
                "S_DDMMyyHHMMA",
                "S_YYMMDDHHMMA_N",
                "S_DDMMyyHHMMA_N",
                "D_YYYYMMDD",
                "D_DDMMYYYY",
                "D_YYYYMMDDHHMMA",
                "D_DDMMYYYYHHMMA",
                "D_YYYYMMDD_N",
                "D_DDMMYYYY_N",
                "D_YYYYMMDDHHMMA_N",
                "D_DDMMYYYYHHMMA_N",
                "S_YYYYMMDD",
                "S_DDMMYYYY",
                "S_YYYYMMDDHHMMA",
                "S_DDMMYYYYHHMMA",
                "S_YYYYMMDDHHMMA_N",
                "S_DDMMYYYYHHMMA_N",
                "D_YYMMDDHHMMSSA_N",
                "D_DDMMyyHHMMSSA_N",
                "S_YYMMDDHHMMSSA",
                "S_DDMMyyHHMMSSA",
                "S_YYMMDDHHMMSSA_N",
                "S_DDMMyyHHMMSSA_N",
                "D_YYYYMMDDHHMMSSA",
                "D_DDMMYYYYHHMMSSA",
                "D_YYYYMMDDHHMMSSA_N",
                "D_DDMMYYYYHHMMSSA_N",
                "S_YYYYMMDDHHMMSSA",
                "S_DDMMYYYYHHMMSSA",
                "S_YYYYMMDDHHMMSSA_N",
                "S_DDMMYYYYHHMMSSA_N",
            ]

        case ArgType.DATESTR:
            test_cases = [
                "20-10-25",
                "20/10/25",
                "25-10-20",
                "25-Oct-20",
                "20-Oct-25",
                "25-Oct-20, 12:00AM",
                "20-Oct-25, 12:00AM",
                "25/10/20",
                "25/10/20, 12:00AM",
                "20/10/25, 12:00AM",
                "25/Oct/20, 12:00AM",
                "20/Oct/25, 12:00AM",
                "2025-10-20",
                "20-10-2025",
                "2025-10-20, 12:00AM",
                "20-10-2025, 12:00AM",
                "2025-Oct-20",
                "20-Oct-2025",
                "2025-Oct-20, 12:00AM",
                "20-Oct-2025, 12:00AM",
                "2025/10/20",
                "20/10/2025",
                "2025/10/20, 12:00AM",
                "20/10/2025, 12:00AM",
                "2025/Oct/20, 12:00AM",
                "20/Oct/2025, 12:00AM",
                "25/10/20, 12:00:00AM",
                "20/10/25, 12:00:00AM",
                "25/Oct/20, 12:00:00AM",
                "20/Oct/25, 12:00:00AM",
                "2025-10-20, 12:00:00AM",
                "20-10-2025, 12:00:00AM",
                "2025-Oct-20, 12:00:00AM",
                "20-Oct-2025, 12:00:00AM",
                "2025/10/20, 12:00:00AM",
                "20/10/2025, 12:00:00AM",
                "2025/Oct/20, 12:00:00AM",
                "20/Oct/2025, 12:00:00AM",
            ]

        case ArgType.TIMEFORMAT:
            test_cases = [
                "D_YYMMDDHHMMA_N",
                "D_DDMMyyHHMMA_N",
                "S_YYMMDDHHMMA",
                "S_DDMMyyHHMMA",
                "S_YYMMDDHHMMA_N",
                "S_DDMMyyHHMMA_N",
                "D_YYYYMMDDHHMMA",
                "D_DDMMYYYYHHMMA",
                "D_YYYYMMDDHHMMA_N",
                "D_DDMMYYYYHHMMA_N",
                "S_YYYYMMDDHHMMA",
                "S_DDMMYYYYHHMMA",
                "S_YYYYMMDDHHMMA_N",
                "S_DDMMYYYYHHMMA_N",
                "D_YYMMDDHHMMSSA_N",
                "D_DDMMyyHHMMSSA_N",
                "S_YYMMDDHHMMSSA",
                "S_DDMMyyHHMMSSA",
                "S_YYMMDDHHMMSSA_N",
                "S_DDMMyyHHMMSSA_N",
                "D_YYYYMMDDHHMMSSA",
                "D_DDMMYYYYHHMMSSA",
                "D_YYYYMMDDHHMMSSA_N",
                "D_DDMMYYYYHHMMSSA_N",
                "S_YYYYMMDDHHMMSSA",
                "S_DDMMYYYYHHMMSSA",
                "S_YYYYMMDDHHMMSSA_N",
                "S_DDMMYYYYHHMMSSA_N",
                "HHMMA",
                "HHMM",
                "HHMMSSA",
                "HHMMSS",
            ]

        case _:
            test_cases = [
                "20-10-25",
            ]

    return test_cases
