package navaneeth;

import org.testng.annotations.*;

/**
 * Demonstrates TestNG lifecycle hooks (annotations).
 * Order: BeforeSuite -> BeforeTest -> BeforeClass -> BeforeMethod -> Test -> AfterMethod -> AfterClass -> AfterTest -> AfterSuite
 */
public class TestNGHooksExample {

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("TestNGHooksExample :: @BeforeSuite - runs once before all tests in the suite");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("TestNGHooksExample :: @AfterSuite - runs once after all tests in the suite");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("TestNGHooksExample :: @BeforeTest - runs before each <test> tag in testng.xml");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("TestNGHooksExample :: @AfterTest - runs after each <test> tag");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("TestNGHooksExample :: @BeforeClass - runs once before the first test in this class");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("TestNGHooksExample :: @AfterClass - runs once after the last test in this class");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("TestNGHooksExample :: @BeforeMethod - runs before every @Test method");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("TestNGHooksExample :: @AfterMethod - runs after every @Test method");
    }

    @Test
    public void testOne() {
        System.out.println("TestNGHooksExample :: @Test testOne executing");
        assert new App().greet("World").contains("World");
    }

    @Test
    public void testTwo() {
        System.out.println("TestNGHooksExample :: @Test testTwo executing");
        assert new App().add(2, 3) == 5;
    }
}
