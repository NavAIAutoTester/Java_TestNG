package navaneeth;

import org.testng.annotations.Test;

/**
 * Demonstrates TestNG test prioritization using priority attribute.
 * Lower priority value runs first. Default priority is 0.
 */
public class TestNGPriorityExample {

    @Test(priority = 3)
    public void testRunThird() {
        System.out.println("Executing test with priority 3");
    }

    @Test(priority = 1)
    public void AtestRunFirst() {
        System.out.println("Executing test with priority 1 (B)");
        //wll be executed first than 'a'
    }

    @Test(priority = 1)
    public void atestRunFirst() {
        System.out.println("Executing test with priority 1 (A)");
    }


    @Test(priority = 2)
    public void testRunSecond() {
        System.out.println("Executing test with priority 2");
    }

    @Test  // default priority = 0, runs before priority 1
    public void testNoPriority() {
        System.out.println("Executing test with default priority (0)");
    }
}
