package navaneeth;

/**
 * Sample application class for testing.
 */
public class App {

    public String greet(String name) {
        return name == null || name.isEmpty() ? "Hello!" : "Hello, " + name + "!";
    }

    public int add(int a, int b) {
        return a + b;
    }

    public boolean isPositive(int n) {
        return n > 0;
    }
}
