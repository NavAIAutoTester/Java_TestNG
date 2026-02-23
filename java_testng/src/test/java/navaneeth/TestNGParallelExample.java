package navaneeth;

import org.testng.annotations.Test;

/**
 * Demonstrates parallel test execution.
 * Configure parallel="methods" or "classes" or "tests" in testng.xml.
 * This class is designed to be run with parallel execution in testng-parallel.xml.
 */
public class TestNGParallelExample {

    @Test
    public void parallelMethodOne() throws InterruptedException {
        Thread.sleep(500);
        System.out.println("Parallel method 1 - Thread: " + Thread.currentThread().getId());
    }

    @Test
    public void parallelMethodTwo() throws InterruptedException {
        Thread.sleep(500);
        System.out.println("Parallel method 2 - Thread: " + Thread.currentThread().getId());
    }

    @Test
    public void parallelMethodThree() throws InterruptedException {
        Thread.sleep(500);
        System.out.println("Parallel method 3 - Thread: " + Thread.currentThread().getId());
    }
}
