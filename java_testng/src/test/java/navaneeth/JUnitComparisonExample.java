package navaneeth;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 example for comparison with TestNG.
 * Run with: mvn test -Dtest=JUnitComparisonExample
 * Or exclude TestNG suite: mvn test -DskipTests=false and ensure both engines run.
 */
class JUnitComparisonExample {

    private App app;

    @BeforeAll
    static void beforeAll() {
        System.out.println("JUnit @BeforeAll - once before all tests");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("JUnit @AfterAll - once after all tests");
    }

    @BeforeEach
    void setUp() {
        app = new App();
        System.out.println("JUnit @BeforeEach - before each test");
    }

    @AfterEach
    void tearDown() {
        System.out.println("JUnit @AfterEach - after each test");
    }

    @Test
    void testGreet() {
        assertEquals("Hello, World!", app.greet("World"));
    }

    @Test
    void testAdd() {
        assertEquals(5, app.add(2, 3));
    }

    @Test
    @DisplayName("Check positive number")
    void testIsPositive() {
        assertTrue(app.isPositive(10));
        assertFalse(app.isPositive(-1));
    }

    @Test
    @Disabled("Example of disabled test")
    void disabledTest() {
        fail("Should not run");
    }
}
