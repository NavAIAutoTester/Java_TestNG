# TestNG Usage Guide

This document explains how to use TestNG in this project: annotations, hooks, prioritization, parallel execution, parameterized execution, XML-based execution, assertions, dependency tests, reports, and CLI execution.

---

## 1. Introduction to TestNG

TestNG (Test Next Generation) is a testing framework inspired by JUnit and NUnit, with support for:

- Annotations and flexible configuration
- Test groups, dependencies, and prioritization
- Parallel execution
- Parameterized and data-driven tests
- XML suite definition
- Rich reporting

**Dependency in this project (pom.xml):**

```xml
<dependency>
    <groupId>org.testng</groupId>
    <artifactId>testng</artifactId>
    <version>7.9.0</version>
    <scope>test</scope>
</dependency>
```

---

## 2. Annotations and Lifecycle Hooks

TestNG uses annotations to define test methods and lifecycle hooks. Execution order:

| Order | Annotation    | Scope        | When it runs |
|-------|---------------|-------------|--------------|
| 1     | `@BeforeSuite`  | Suite       | Once before all tests in the suite |
| 2     | `@BeforeTest`   | &lt;test&gt; | Before each &lt;test&gt; in XML |
| 3     | `@BeforeClass`  | Class       | Once before the first test in the class |
| 4     | `@BeforeMethod` | Method      | Before every @Test method |
| 5     | `@Test`         | Method      | The actual test |
| 6     | `@AfterMethod`  | Method      | After every @Test method |
| 7     | `@AfterClass`   | Class       | Once after the last test in the class |
| 8     | `@AfterTest`    | &lt;test&gt; | After each &lt;test&gt; in XML |
| 9     | `@AfterSuite`   | Suite       | Once after all tests in the suite |

**Example:** See `TestNGHooksExample.java`. Use `@BeforeMethod` for setup (e.g. init driver) and `@AfterMethod` for teardown (e.g. quit driver).

---

## 3. Writing Tests with @Test

```java
@Test
public void myTest() {
    // test logic
}
```

**Common @Test attributes:**

| Attribute | Description | Example |
|-----------|-------------|---------|
| `priority` | Execution order (lower first) | `@Test(priority = 1)` |
| `enabled` | Run or skip | `@Test(enabled = false)` |
| `description` | Short description | `@Test(description = "Login test")` |
| `groups` | Group name(s) | `@Test(groups = "smoke")` |
| `dependsOnMethods` | Depends on other method(s) | `@Test(dependsOnMethods = "login")` |
| `dependsOnGroups` | Depends on group(s) | `@Test(dependsOnGroups = "setup")` |
| `dataProvider` | Name of DataProvider | `@Test(dataProvider = "data")` |
| `expectedExceptions` | Expected exception type | `@Test(expectedExceptions = IOException.class)` |
| `timeOut` | Max time in ms | `@Test(timeOut = 5000)` |
| `invocationCount` | How many times to run | `@Test(invocationCount = 3)` |

---

## 4. Prioritization

Tests run in method name order by default. Use `priority` to control order:

```java
@Test(priority = 1)
public void firstTest() { }

@Test(priority = 2)
public void secondTest() { }

@Test  // default priority = 0, runs before 1
public void zeroPriority() { }
```

**Example:** `TestNGPriorityExample.java`. Lower numeric value runs first; same priority order is not guaranteed.

---

## 5. Parallel Execution

Configure parallelism in the **suite XML**, not in the annotation:

```xml
<suite name="Parallel Suite" parallel="methods" thread-count="4">
```

**Values for `parallel`:**

- `methods` – each test method in a separate thread
- `tests` – &lt;test&gt; tags run in parallel
- `classes` – classes run in parallel
- `instances` – parallel by instance (with factory)

**Example:** `testng-parallel.xml` and `TestNGParallelExample.java`.

**Run parallel suite:**

```bash
mvn test -Ptestng-parallel
```

---

## 6. Parameterized Execution

### 6.1 Parameters from testng.xml (@Parameters)

In **testng.xml**:

```xml
<suite name="Suite">
    <parameter name="username" value="admin"/>
    <parameter name="password" value="secret"/>
    <test name="Test">
        <classes>
            <class name="navaneeth.MyTest"/>
        </classes>
    </test>
</suite>
```

In Java:

```java
@Test
@Parameters({"username", "password"})
public void login(String username, String password) {
    // use username, password
}
```

Parameters can be defined at suite or test level; test-level overrides suite-level.

### 6.2 DataProvider (data-driven tests)

A **DataProvider** returns a 2D `Object[][]` (or `Iterator<Object[]>`). Each row is one test invocation.

```java
@DataProvider(name = "users")
public Object[][] userData() {
    return new Object[][]{
        {"user1", "pass1"},
        {"user2", "pass2"}
    };
}

@Test(dataProvider = "users")
public void login(String user, String pass) {
    // runs twice with (user1,pass1) and (user2,pass2)
}
```

**Example:** `TestNGParameterizedExample.java` (both `@Parameters` and `@DataProvider`).

---

## 7. XML-Based Execution

TestNG suites are defined in XML. Benefits:

- Select which classes/methods/groups run
- Pass parameters
- Configure parallel execution
- Reuse same classes in different suites

**Minimal suite:**

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">
<suite name="My Suite">
    <test name="My Test">
        <classes>
            <class name="navaneeth.MyTestClass"/>
        </classes>
    </test>
</suite>
```

**Run with Maven:**

```bash
mvn test -Ptestng-xml
```

Or with a specific file:

```bash
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```

**In this project:**

- `src/test/resources/testng.xml` – main suite (hooks, priority, parameters, assertions, dependencies)
- `src/test/resources/testng-parallel.xml` – parallel methods

---

## 8. Assertions

Use `org.testng.Assert` to fail the test when a condition is not met:

| Method | Usage |
|--------|--------|
| `Assert.assertEquals(actual, expected)` | Equals (with optional message) |
| `Assert.assertNotEquals(actual, expected)` | Not equals |
| `Assert.assertTrue(condition)` | Boolean true |
| `Assert.assertFalse(condition)` | Boolean false |
| `Assert.assertNull(object)` | Must be null |
| `Assert.assertNotNull(object)` | Must not be null |
| `Assert.assertSame(actual, expected)` | Same reference |
| `Assert.assertNotSame(actual, expected)` | Different references |
| `Assert.fail(message)` | Force failure |

For floating point: `Assert.assertEquals(actual, expected, delta)`.

**Expected exceptions:**

```java
@Test(expectedExceptions = IllegalArgumentException.class)
public void shouldThrow() {
    throw new IllegalArgumentException();
}
```

**Example:** `TestNGAssertionsExample.java`.

---

## 9. Dependency Tests

Tests can depend on other methods or groups. If a dependency fails or is skipped, dependent tests are skipped (unless `alwaysRun = true`).

**dependsOnMethods:**

```java
@Test
public void login() { }

@Test(dependsOnMethods = "login")
public void doSomethingAfterLogin() { }
```

**dependsOnGroups:**

```java
@Test(groups = "setup")
public void setup() { }

@Test(dependsOnGroups = "setup")
public void needsSetup() { }
```

**Example:** `TestNGDependencyExample.java`.

---

## 10. Running Tests

### 10.1 Via Maven (Surefire)

- **All tests (TestNG + JUnit):**  
  `mvn test`

- **TestNG suite from XML:**  
  `mvn test -Ptestng-xml`  
  or  
  `mvn test -DsuiteXmlFile=src/test/resources/testng.xml`

- **Single class:**  
  `mvn test -Dtest=TestNGHooksExample`

- **Single method:**  
  `mvn test -Dtest=TestNGHooksExample#testOne`

### 10.2 Via TestNG CLI

1. Compile and get classpath (example for Unix):

```bash
mvn test-compile dependency:copy-dependencies -DincludeScope=test -DoutputDirectory=target/test-lib
```

2. Run TestNG with suite file:

```bash
java -cp "target/test-classes:target/classes:target/test-lib/*" org.testng.TestNG src/test/resources/testng.xml
```

Windows (use `;` instead of `:` in classpath):

```cmd
java -cp "target/test-classes;target/classes;target/test-lib/*" org.testng.TestNG src/test/resources/testng.xml
```

3. Optional: specify report output:

```bash
java -cp "..." org.testng.TestNG -d test-output src/test/resources/testng.xml
```

---

## 11. Reports

### 11.1 Maven Surefire reports

After `mvn test`:

- **Directory:** `target/surefire-reports/`
- **Content:** TXT summaries and XML (e.g. for CI)

### 11.2 TestNG reports

When tests are run through TestNG (suite XML or TestNG API):

- **Default output:** often `test-output/` (or as configured)
- **index.html:** main TestNG report (passed/failed/skipped, groups, times)

To get TestNG HTML reports when using Maven, run the suite with the `testng-xml` profile so TestNG engine and its listeners run:

```bash
mvn test -Ptestng-xml
```

Then open `test-output/index.html` (or the path your setup uses).

### 11.3 Custom listeners

Implement `ITestListener` or `IReporter` and register in suite XML:

```xml
<suite>
    <listeners>
        <listener class-name="navaneeth.MyListener"/>
    </listeners>
    ...
</suite>
```

---

## 12. Summary Checklist

| Feature | Where to configure | Example in project |
|--------|---------------------|--------------------|
| Hooks / lifecycle | Annotations on methods | `TestNGHooksExample` |
| Priority | `@Test(priority = n)` | `TestNGPriorityExample` |
| Parallel | `parallel` and `thread-count` in XML | `testng-parallel.xml` |
| Parameters | &lt;parameter&gt; in XML + `@Parameters` | `testng.xml` + `TestNGParameterizedExample` |
| DataProvider | `@DataProvider` + `@Test(dataProvider = "name")` | `TestNGParameterizedExample` |
| XML suite | `testng.xml` | `testng.xml`, `testng-parallel.xml` |
| Assertions | `Assert.*` | `TestNGAssertionsExample` |
| Dependencies | `dependsOnMethods` / `dependsOnGroups` | `TestNGDependencyExample` |
| Run via Maven | `mvn test`, `-Ptestng-xml`, `-Dtest=` | README.md |
| Run via CLI | `java ... org.testng.TestNG suite.xml` | README.md, section above |
| Reports | Surefire: `target/surefire-reports`; TestNG: `test-output` | After `mvn test` or CLI run |

For a side-by-side with JUnit, see **JUNIT_VS_TESTNG.md**.
