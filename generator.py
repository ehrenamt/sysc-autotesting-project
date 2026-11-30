"""
AI LABEL: No AI was used in this file.
--------------------------------------------------------------------------------
generator.py

(Interim)

Implementation of an automated test-case generator based on simple JSON
models.
--------------------------------------------------------------------------------
"""

# Python standard library imports
import io
from itertools import cycle, product
import os
import json
import sys
import time

# PyPI imports
from allpairspy import AllPairs

# project imports
from ArgType import ArgType

class TestGenerator:

    def write_tests(self, out_filename, frames):
        with open(out_filename, "w") as file:
            json.dump(frames, file, indent=4)


    def match_type(self, arg_type):

        test_cases = []

        match arg_type:

            case ArgType.DOUBLE:
                test_cases = [-10.0, 0.0 , 10.0]

            case ArgType.DOUBLESTR:
                test_cases = [
                    "-10.0",
                     "0.0",
                      "10.0",
                      "invalid"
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
                    "D_YYYYMMDD_N"
                ]

            case ArgType.DATEFORMATSPARSEABLE:
                test_cases = [
                    "D_DDMMyy",
                    "S_DDMMyy",
                ]

            case ArgType.DATETIMESTR:
                test_cases = [
                    "20-10-25",
                ]

            case _:
                test_cases = [
                    "20-10-25",
                ]

        return test_cases


    def category_partition_solver(self, data):

        frames = []
        possible_vals = []
        arg_order = []

        for arg_name, arg_t in data.items():

            arg_order.append(arg_name)

            test_cases = self.match_type(arg_t)

            possible_vals.append(test_cases)

        # each value once
        # max_possible_values = max(len(vallist) for vallist in possible_vals)
        # cycles = [cycle(val) for val in possible_vals]
        # for _ in range(max_possible_values):
        #     temp = []
        #
        #     for vallist in cycles:
        #         temp.append(next(vallist))
        #
        #     frame = dict(zip(arg_order, temp))
        #     frames.append(frame)

        # all combinations
        arg_product = product(*possible_vals)

        for combination in arg_product:
            frames.append(dict(zip(arg_order, combination)))

        return frames


    def combinatorial_solver(self, data):

        frames = []
        possible_vals = []
        arg_order = []

        for arg_name, arg_t in data.items():

            test_cases = []
            test_cases = self.match_type(arg_t)
            arg_order.append(arg_name)

            possible_vals.append(test_cases)

        # pairwise_seen = set()
        arg_product = product(*possible_vals)

        # guard | combinations only needed if more than one parameter
        if len(possible_vals) > 1:
            arg_product = list(AllPairs(possible_vals))

        for combination in arg_product:
            frames.append(dict(zip(arg_order, combination)))

        return frames


    def generate_combinatorial(self, target: str):

        with open(target, "r", encoding="utf-8") as file:
            model = json.load(file)

        for f_name, f_data in model.items():
            args = f_data['argtypes']

            combinatorial_frames = self.combinatorial_solver(args)
            self.write_tests(
                f"src/test/resources/{f_name}-combinatorial.json",
                combinatorial_frames
            )


    def generate_category_partition_frames(self, target: str):

        with open(target, "r", encoding="utf-8") as file:
            model = json.load(file)

        for f_name, f_data in model.items():
            args = f_data['argtypes']

            partitioned_frames = self.category_partition_solver(args)
            self.write_tests(
                f"src/test/resources/{f_name}-category-partition.json",
                partitioned_frames
            )


    def main(self):

        print("---------------------------------------------------------------")
        print("BEGIN \t test frame generation for DateHelper")

        start = time.perf_counter()
        self.generate_combinatorial("./genresources/datehelper-textmodel.json")

        self.generate_category_partition_frames(
            "./genresources/datehelper-textmodel.json"
        )

        print("END \t test frame generation for DateHelper")
        print("BEGIN \t test frame generation for Quadratic")

        self.generate_combinatorial("./genresources/quadratic-textmodel.json")

        self.generate_category_partition_frames(
            "./genresources/quadratic-textmodel.json"
        )

        end = time.perf_counter()

        print("END \t test frame generation for Quadratic.")
        print("---------------------------------------------------------------")
        print(f"Frames generated in {end - start:0.4f} seconds.")
        print("---------------------------------------------------------------")


if __name__ == "__main__":
    test_generator = TestGenerator()
    test_generator.main()
