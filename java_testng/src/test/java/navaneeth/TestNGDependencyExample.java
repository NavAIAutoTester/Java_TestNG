package navaneeth;

import org.testng.annotations.Test;

/**
 * Demonstrates TestNG dependency tests: dependsOnMethods, dependsOnGroups.
 * Dependent tests run only when the tests they depend on pass.
 */
public class TestNGDependencyExample {

    @Test
    public void login() {
        System.out.println("Login test - must run first");
        // Simulate login success
    }

    @Test(dependsOnMethods = "login")
    public void navigateToDashboard() {
        System.out.println("Navigate - depends on login");
    }

    @Test(dependsOnMethods = "navigateToDashboard")
    public void verifyDashboard() {
        System.out.println("Verify dashboard - depends on navigate");
    }

    @Test(dependsOnMethods = "login", alwaysRun = false)
    public void logout() {
        System.out.println("Logout - depends on login");
    }

    @Test(groups = "setup")
    public void setupGroupTest() {
        System.out.println("Group: setup");
    }

    @Test(groups = "feature", dependsOnGroups = "setup")
    public void featureTest() {
        System.out.println("Group: feature, depends on setup group");
    }
}
