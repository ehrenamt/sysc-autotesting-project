# Comparing Combinatorial, Categorical, and Metamorphic Test Coverages

This project uses Java, Gradle and Python. Required Gradle packages and versions
are defined in ```build.gradle```. Required Python packages are defined in
requirements.txt.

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
generator is run as a separate step*; first run generator.py to generate the test
cases, then run a test suite and view the reports to measure how well the
generated cases achieved.

First, install the required packages.

```shell
pip install -r requirements.txt
```
Then generate all test cases for all tests by running

```shell
python generator.py
```

The repo includes the gradle.jar needed to run execute the gradle commands.

*To be completely accurate, test frame generation is actually a two-step process.
Generator.py reads a JSON model to select the blocks and combinations, but
cannot create the necessary Java objects for expected outputs. Where necessary,
an individual test will complete the generation step by reading Python's
placeholder values and replacing them with the appropriate Java objects before
passing them into the SUT methods and constructing the oracles.

### Test Suites

```build.gradle``` is configured to create a JaCoCo test report after running
any tests. The JaCoCo test report will be located at
```/build/reports/jacoco/test/html/index.html```.

Pitest by default will target all tests; in order to generate results for a
specific testing suite, uncomment the corresponding line in ```build.gradle```.

#### Metamorphic Test Suite

```shell
.\gradlew test --tests "sysc.*MetamorphicTest.*"
```

Comment out line 49 in ```build.gradle``` for pitest to target metamorphic tests only.
Then run

```shell
.\gradlew pitest
```

#### Combinatorial Test Suite

```shell
.\gradlew test --tests "sysc.*CombinatorialTest.*"
```

Comment out line 50 in ```build.gradle``` for pitest to target combinatorial tests only.
Then run

```shell
.\gradlew pitest
```

#### Category-Partition Test Suite

```shell
.\gradlew test --tests "sysc.*CategoryPartitionTest.*"
```

Comment out line 51 in ```build.gradle``` for pitest to target category-partition tests only.
Then run

```shell
.\gradlew pitest
```

### All Tests

```shell
.\gradlew test
```

Comment out lines 49,50,51 in ```build.gradle``` for pitest to target all tests.

```shell
.\gradlew pitest
```

# Project Tools

All project tools used for this project are free and open-source Java and
Python packages.

- Junit 5.11
- Junit Pioneer 2.3
- JaCoCo 0.8.13.20250402083
- Pitest 1.19
- allpairspy 2.5.1
