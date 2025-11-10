# JBehave Example Project

This project demonstrates Behavior-Driven Development (BDD) in Java using JBehave.

## Structure

- `src/main/java/com/example/model/Thing.java`: A sample model class.
- `src/main/java/com/example/steps/MySteps.java`: Step definitions for BDD stories.
- `src/main/java/com/example/MyStories.java`: JBehave runner configuration.
- `src/main/resources/com/example/stories/`: Contains `.story` files with BDD scenarios.

## Running Stories

**Important:** Make sure you are inside the `jbehave` folder before running the tests.

To run JBehave stories and see results:

```bash
cd jbehave
mvn integration-test
```

## Adding Scenarios

Add more `.story` files in `src/main/resources/com/example/stories/` and implement step definitions in `MySteps.java`.

## Requirements

- Java 8+
- Maven

## Purpose

Use this repo to learn how BDD and JBehave work together for clear, executable software requirements.
