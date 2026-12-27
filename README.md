# Fibonacci_Java

A collection of Java examples for generating Fibonacci numbers. The repository contains a NetBeans/Ant project and several standalone examples contributed in separate source folders.

## Contents

- `src/fibo/Fibo.java` and `src/fibo/Fibonacci.java`: the NetBeans project's configured entry point and Fibonacci implementation.
- `src/Fibonacci.java`: a standalone recursive implementation that prints values from index 0 through 30.
- `src/FibonacciOptimization1.java` and `src/FibonacciRetracement.java`: additional recursive examples.
- Other folders under `src/` contain contributed examples; inspect each source file for its package and entry point.

The examples are not a single unified library. Some classes use different package declarations or class names, so compile/run them separately rather than assuming every source file belongs to one application.

## Requirements

- JDK 8 or later. The checked-in NetBeans project sets both `javac.source` and `javac.target` to Java 8.
- Apache Ant, when building outside the NetBeans IDE.

## Build with Apache Ant

From the repository root:

```bash
ant clean
ant jar
```

The project build file is `build.xml`; the configured main class is `fibo.Fibo`. The build output is configured under `dist/`.

To run the project from NetBeans, open the repository as an existing Java project and use the configured Run action.

## Fibonacci sequence convention

The standard sequence starts with:

```text
F(0) = 0
F(1) = 1
F(n) = F(n - 1) + F(n - 2), for n >= 2
```

The standalone `src/Fibonacci.java` example uses a recursive method and prints the first 31 values (indices 0 through 30). Recursive implementations are useful for demonstrating the recurrence, but their repeated subproblem evaluation makes them inefficient for larger indices.

## Project structure

```text
Fibonacci_Java/
├── build.xml
├── manifest.mf
├── nbproject/       # NetBeans project configuration
├── src/             # Main and contributed Java examples
└── test/fibo/       # Dependency-free regression checks
```

## Tests

The regression checks for the configured `fibo.Fibonacci` implementation use no external test framework. From the repository root, compile and run them with JDK 8 or later:

```bash
mkdir -p build/test-classes
javac -source 8 -target 8 -d build/test-classes src/fibo/Fibonacci.java test/fibo/FibonacciTest.java
java -cp build/test-classes fibo.FibonacciTest
```

The test program exits with an `AssertionError` when an expected value differs and prints a success message when all checks pass. These checks cover base cases, known sequence values, and repeated access to the memoized result. The separate contributed examples are not covered by this test.

## License

See [LICENSE](LICENSE) for the license terms.
