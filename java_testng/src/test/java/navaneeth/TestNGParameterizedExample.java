package navaneeth;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

/**
 * Demonstrates parameterized execution in TestNG:
 * 1. @Parameters - parameters from testng.xml
 * 2. @DataProvider - data-driven tests with multiple rows
 */
public class TestNGParameterizedExample {

    @Test
    @Parameters({"a", "b", "expectedSum"})
    public void testAddWithXmlParams(@Optional("2") int a, @Optional("3") int b, @Optional("5") int expectedSum) {
        int result = new App().add(a, b);
        System.out.println("Running test with data: " + a + " + " + b + " = " + expectedSum);
        assert result == expectedSum : "Expected " + expectedSum + " but got " + result;
    }

    @DataProvider(name = "addData")
    public static Object[][] addDataProvider() {
        return new Object[][]{
                {1, 2, 3},
                {0, 0, 0},
                {-1, 1, 0},
                {10, 20, 30}
        };
    }

    @Test(dataProvider = "addData")
    public void testAddWithDataProvider(int a, int b, int expectedSum) {
        System.out.println("Running test with data: " + a + " + " + b + " = " + expectedSum);
        int result = new App().add(a, b);
        assert result == expectedSum : "Expected " + expectedSum + " but got " + result;
    }

    @DataProvider(name = "greetData")
    public static Object[][] greetDataProvider() {
        return new Object[][]{
                {"Alice", "Hello, Alice!"},
                {"Bob", "Hello, Bob!"},
                {"", "Hello!"}
        };
    }

    @Test(dataProvider = "greetData")
    public void testGreetWithDataProvider(String name, String expected) {
        String result = new App().greet(name);
        System.out.println("Running test with data: " + name + " = " + expected);
        assert result.equals(expected) : "Expected '" + expected + "' but got '" + result + "'";
    }

    @DataProvider(name = "browsers")
    public static Object[][] browsersDataProvider() {
        return new Object[][]{
                {"chrome", "chrome1"},
                {"firefox", "firefox1"},
                {"edge", "edge1"}
        };
    }
    @Test(dataProvider = "browsers")
    public void testBrowser(String browser, String expected) {
        System.out.println("Running test with data:  = " + expected);
    }
}
