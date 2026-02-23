package navaneeth;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Demonstrates TestNG assertions: assertEquals, assertTrue, assertFalse,
 * assertNotNull, assertNull, assertSame, fail, etc.
 */
public class TestNGAssertionsExample {

    private final App app = new App();

    @Test
    public void testAssertEquals() {
        Assert.assertEquals(app.add(2, 3), 5);
        Assert.assertEquals(app.greet("Test"), "Hello, Test!");
    }

    @Test
    public void testAssertEqualsWithMessage() {
        Assert.assertEquals(app.add(1, 1), 2, "1+1 should be 2");
    }

    @Test
    public void testAssertTrueAndAssertFalse() {
        Assert.assertTrue(app.isPositive(10));
        Assert.assertFalse(app.isPositive(-5));
        Assert.assertFalse(app.isPositive(0));
    }

    @Test
    public void testAssertNotNullAndAssertNull() {
        Assert.assertNotNull(app.greet("X"));
        String empty = "";
        Assert.assertNotNull(empty);
    }

    @Test
    public void testAssertSame() {
        Object a = new Object();
        Object ref = a;
        Assert.assertSame(a, ref);
    }

    @Test
    public void testAssertNotSame() {
        Assert.assertNotSame(new Object(), new Object());
    }

    @Test
    public void testAssertEqualsCollection() {
        List<String> expected = Arrays.asList("a", "b", "c");
        List<String> actual = Arrays.asList("a", "b", "c");
        Assert.assertEquals(actual, expected);
    }

    @Test
    public void testAssertEqualsDoubleWithDelta() {
        double expected = 0.1 + 0.2;
        double actual = 0.3;
        Assert.assertEquals(actual, expected, 0.0001);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testExpectedException() {
        throw new IllegalArgumentException("Expected");
    }

    @Test(expectedExceptions = NumberFormatException.class)
    public void testExpectedExceptionFromCode() {
        Integer.parseInt("not-a-number");
    }
}
