package fibo;

/**
 * Dependency-free regression checks for the two Fibonacci implementations.
 * Run with: java -cp build/test-classes fibo.FibonacciTest
 */
public final class FibonacciTest {
    private FibonacciTest() { }

    public static void main(String[] args) {
        Fibonacci fibonacci = new Fibonacci();
        assertEquals(0L, fibonacci.fibonacci_standard(0), "standard F(0)");
        assertEquals(1L, fibonacci.fibonacci_standard(1), "standard F(1)");
        assertEquals(55L, fibonacci.fibonacci_standard(10), "standard F(10)");
        assertEquals(0L, fibonacci.fibonacci_optimized(0), "optimized F(0)");
        assertEquals(1L, fibonacci.fibonacci_optimized(1), "optimized F(1)");
        assertEquals(55L, fibonacci.fibonacci_optimized(10), "optimized F(10)");
        assertEquals(12586269025L, fibonacci.fibonacci_optimized(50), "optimized F(50)");
        assertEquals(12586269025L, fibonacci.fibonacci_optimized(50), "cached optimized F(50)");
        System.out.println("All Fibonacci regression checks passed.");
    }

    private static void assertEquals(long expected, long actual, String label) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }
}
