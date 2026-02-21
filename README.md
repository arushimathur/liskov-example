# Liskov Substitution Principle Example

This project demonstrates the Liskov Substitution Principle (LSP) from SOLID principles using Java.

## What is LSP?

The Liskov Substitution Principle states that objects of a superclass should be replaceable with objects of its subclasses without affecting the correctness of the program.

## The Problem

A common violation occurs with Rectangle and Square classes. If Square extends Rectangle but overrides `setWidth()` and `setHeight()` to maintain equal dimensions, it breaks the expected behavior of Rectangle.

## Running the Example

### With Maven (if installed)
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.example.Main"
```

### Manual Compilation
```bash
javac -source 1.8 -target 1.8 -d . src/main/java/com/example/*.java
java com.example.Main
```

## Output Explanation

The program shows two parts:

1. **LSP Violation**: Square extends Rectangle but behaves unexpectedly when treated as a Rectangle.
2. **LSP Compliant Design**: Both Rectangle and Square implement a common Shape interface, allowing proper substitution.

## Classes

- `Rectangle`: Base class with width and height
- `Square`: Extends Rectangle but violates LSP
- `Shape`: Interface for shapes
- `ProperRectangle`: Implements Shape correctly
- `ProperSquare`: Implements Shape correctly
- `Main`: Demonstrates both violation and correct implementation