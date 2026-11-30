# Comparing Combinatorial, Categorical, and Metamorphic Test Coverages

This project uses JDK 17, Gradle 8.14, and Python. Required packages and versions are
defined in ```build.gradle```.

Please follow my guide in order to be able to reproduce the exact results as
shown in the report.

## Project Structure

The two case studies, ```Quadratic.java``` and ```DateHelper.java```, are placed
in ```src/main/java/sysc```. These files have been modified slightly to bypass
the need of Android components - please read the comments at the beginning of
these files.

My test implementations are located in ```src/test/java/sysc``` and the
resource files used by the test files are located in ```src/test/resources```.
The resource files already existing here are for metamorphic tests. Running
the test case generator will place a new JSON file for each combinatorial and
category-partition test method.

## Guide

The test case generator is implemented in generator.py at the project root. The
generator is run as a separate step; first run generator.py to generate the test
cases, then run a test suite and view the reports to measure how well the
generated cases achieved.

# Commands

## Installing Packages

```shell
pip install -r requirements.txt
```

## Test Case Generation

The test case generator is implemented in Python. Generate all test cases for
all tests by running

```shell
python generator.py
```

## Tests

```build.gradle``` is configured to create a JaCoCo test report after running
any tests. The JaCoCo test report will be located at
```/build/reports/jacoco/test/html/index.html```.

### Metamorphic Test Suite

```shell
.\gradlew test --tests "sysc.*.testMetamorphic*"
```

### Combinatorial Test Suite

```shell
.\gradlew test --tests "sysc.*.testCombinatorial*"
```

### Category-Partition Test Suite

```shell
.\gradlew test --tests "sysc.*.testCategoryPartition*"
```

# Project Tools

All project tools used for this project are free and open-source Java and
Python packages.

- Junit 5.11
- Junit Pioneer 2.3
- JaCoCo 0.8.13.20250402083
- Pitest 1.19
