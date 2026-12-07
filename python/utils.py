"""
AI statement: No AI was used in this file.
--------------------------------------------------------------------------------
utils.py

Helpers to assign test inputs based on argument type.
--------------------------------------------------------------------------------
"""
# Python standard library imports
import time

# project imports
from python.ArgType import ArgType


def match_type(arg_t):

    test_cases = []

    match arg_t:

        case ArgType.DOUBLE:
            test_cases = [-4.0, 0.0 , 2.0, 2251087436, 0.000001]

        case ArgType.DOUBLESTR:
            test_cases = [
                "-10.0",
                "0.0",
                "10.0",
                "2251087436",
                "0.000001",
                "invalid"
              ]

        case ArgType.INT:
            test_cases = [-1, 0, 1]

        case ArgType.LONG:
            test_cases = [
                # satifies today, positive sign
                int(time.time_ns() // 1_000_000),
                -1720875040000, # satisfies past, negative sign
                int((time.time_ns() // 1_000_000) + 86_400_000), # satisfies future, positive sign
                0, # satisfies zero sign, past
            ]

        case ArgType.LONGSTR:
            test_cases = [
                "-1720875040000", # satisfies past, negative sign
                "1720875040000", # satisfies future, positive sign
                "0", # satisfies zero sign, past
                str(time.time_ns() // 1_000_000)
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
                "NODATE",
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

    return test_cases


def match_type_combinatorial(arg_t):

    test_cases = []

    match arg_t:

        case ArgType.DOUBLE:
            test_cases = [-4.0, 0.0, 2.0]

        case ArgType.DOUBLESTR:
            test_cases = ["-4.0", "0.0", "2.0", "invalid"]

        case ArgType.INT:
            test_cases = [-5, 0, 20]

        case ArgType.LONG:
            test_cases = [-1720875040000, 1720875040000, 0]

        case ArgType.LONGSTR:
            test_cases = ["-1720875040000", "1720875040000", "0"]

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

    return test_cases
