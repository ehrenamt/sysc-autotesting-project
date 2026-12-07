"""
AI LABEL: No AI was used in this file.
--------------------------------------------------------------------------------
generator.py

Implementation of an automated test-case generator based on simple JSON models.
--------------------------------------------------------------------------------
"""

# Python standard library imports
import io
from itertools import product
import os
import json
import sys
import time

# PyPI imports
from allpairspy import AllPairs

# project imports
from python.ArgType import ArgType
from python.utils import match_type, match_type_combinatorial

class TestGenerator:

    def write_tests(self, out_filename, frames):
        with open(out_filename, "w") as file:
            json.dump(frames, file, indent=4)

    def category_partition_solver(self, data):

        frames = []
        possible_vals = []
        arg_order = []

        for arg_name, arg_t in data.items():

            arg_order.append(arg_name)

            test_cases = match_type(arg_t)

            possible_vals.append(test_cases)

        arg_product = product(*possible_vals)

        # Implements Pair-Wise Coverage (PWC): A value from each block for
        # each characteristic must be combined with a value from every block for
        # each other characteristic.
        if len(possible_vals) > 1:
            # guard | combinations only needed if more than one parameter
            arg_product = list(AllPairs(possible_vals))

        for combination in arg_product:
            frames.append(dict(zip(arg_order, combination)))

        return frames


    def combinatorial_solver(self, data):

        frames = []
        possible_vals = []
        arg_order = []

        for arg_name, arg_t in data.items():

            test_cases = []
            test_cases = match_type_combinatorial(arg_t)
            arg_order.append(arg_name)
            possible_vals.append(test_cases)

        arg_product = product(*possible_vals)

        # For one- and two-argument methods, all-pairs is equivalent to pairwise
        # combinations. However, three-argument pairwise combinations would not
        # sufficiently cover the interactions we'd like to test (may result in
        # discriminant == 0 never being reached) and as such we decided to
        # perform all-combinations testing in order to guarantee that certain
        # branches are taken. No methods have more than 3 methods so for this
        # project it is feasibe.
        for combination in arg_product:
            frames.append(dict(zip(arg_order, combination)))

        return frames


    def generate_combinatorial_frames(self, target: str):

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
        self.generate_combinatorial_frames(
            "./genresources/datehelper-textmodel.json"
        )

        self.generate_category_partition_frames(
            "./genresources/datehelper-textmodel.json"
        )

        print("END \t test frame generation for DateHelper")
        print("BEGIN \t test frame generation for Quadratic")

        self.generate_combinatorial_frames(
            "./genresources/quadratic-textmodel.json"
        )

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
