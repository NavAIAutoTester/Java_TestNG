# JUnit vs TestNG

This document compares **JUnit** (JUnit 5 / Jupiter) and **TestNG** to help choose the right framework and use both in this project.

---

## 1. Overview

| Aspect | JUnit 5 (Jupiter) | TestNG |
|--------|-------------------|--------|
| **Origin** | JUnit 4 evolved; JUnit 5 = platform + Jupiter + Vintage | Designed as “next generation” after JUnit 4 |
| **Philosophy** | Simple, unit-test focused, standard in Java ecosystem | Rich features for unit + integration + suite organization |
| **Default in** | Spring Boot, many Java tutorials, IDEs | Many enterprise/automation projects, Selenium guides |
| **License** | EPL 2.0 | Apache 2.0 |

Both can coexist in the same Maven project (this project includes both).

---

## 2. Annotations and Lifecycle

### 2.1 Test identification

| JUnit 5 | TestNG |
|---------|--------|
| `@Test` | `@Test` |

### 2.2 Lifecycle (hooks)

| JUnit 5 | TestNG | Scope |
|---------|--------|--------|
| `@BeforeAll` (static) | `@BeforeSuite` | Once per suite |
| – | `@BeforeTest` | Per &lt;test&gt; in XML |
| `@BeforeEach` | `@BeforeMethod` | Before each test method |
| – | `@BeforeClass` | Once per class |
| `@AfterEach` | `@AfterMethod` | After each test method |
| – | `@AfterClass` | Once per class |
| – | `@AfterTest` | Per &lt;test&gt; in XML |
| `@AfterAll` (static) | `@AfterSuite` | Once per suite |

- **JUnit:** `BeforeAll`/`AfterAll` are “suite-like” (e.g. one class or one engine run); no built-in XML suite.
- **TestNG:** Suite is defined in XML; `@BeforeSuite`/`@AfterSuite` run once per suite.

### 2.3 Ignoring / disabling

| JUnit 5 | TestNG |
|---------|--------|
| `@Disabled` | `@Test(enabled = false)` |

---

## 3. Assertions

| JUnit 5 | TestNG |
|---------|--------|
| `org.junit.jupiter.api.Assertions.*` | `org.testng.Assert.*` |
| `assertEquals(expected, actual)` | `assertEquals(actual, expected)` |
| `assertTrue(condition)` | `assertTrue(condition)` |
| `assertFalse(condition)` | `assertFalse(condition)` |
| `assertNull` / `assertNotNull` | `assertNull` / `assertNotNull` |
| `assertThrows(Exception.class, () -> ...)` | `@Test(expectedExceptions = Exception.class)` |
| `assertAll(...)` for multiple assertions | Multiple `Assert.*` calls (first failure fails the test) |

**Argument order:** JUnit often uses `(expected, actual)`; TestNG uses `(actual, expected)`. Both support an optional message.

---

## 4. Parameterized and Data-Driven Tests

### 4.1 JUnit 5

- **@ParameterizedTest** with sources: `@CsvSource`, `@MethodSource`, `@ValueSource`, etc.
- Parameters are defined in code or annotations, not in an external XML.

```java
@ParameterizedTest
@CsvSource({"1,2,3", "0,0,0"})
void add(int a, int b, int sum) {
    assertEquals(sum, app.add(a, b));
}
```

### 4.2 TestNG

- **@Parameters**: values come from **testng.xml** (suite/test level). Good for environment or high-level config.
- **@DataProvider**: data in Java (e.g. `Object[][]` or `Iterator<Object[]>`). Good for many data-driven cases.

```java
@Test(dataProvider = "data")
void withData(int a, int b, int sum) { ... }
```

**Summary:** TestNG has built-in XML parameters and a single, flexible DataProvider mechanism. JUnit 5 has multiple parameter sources but no XML-based parameters.

---

## 5. Execution Order and Dependencies

### 5.1 Order

- **JUnit 5:** `@Order(n)` (with `@TestMethodOrder`) or method order; no “priority” attribute.
- **TestNG:** `@Test(priority = n)` (lower runs first).

### 5.2 Dependencies

- **JUnit 5:** No built-in “depends on method/group”. You orchestrate via order or separate tests.
- **TestNG:**  
  - `@Test(dependsOnMethods = "methodName")`  
  - `@Test(dependsOnGroups = "groupName")`  
  If a dependency fails, dependent tests are skipped (unless `alwaysRun = true`).

So: **dependency management is a TestNG strength** when you need “run B only if A passed.”

---

## 6. Groups vs Tags

- **JUnit 5:** `@Tag("name")`; run with `mvn test -Dgroups=name` (Surefire) or IDE.
- **TestNG:** `@Test(groups = "name")`; run by group from **testng.xml** or CLI:
  - In XML: `<groups><run><include name="smoke"/></run></groups>`
  - Or: `-groups smoke`

TestNG groups are also used for **dependsOnGroups**, so they double as dependency and selection mechanism.

---

## 7. Parallel Execution

- **JUnit 5:** Parallel execution is supported by the engine (e.g. `junit-platform.properties`: `parallel.enabled=true`). Configuration is engine-specific.
- **TestNG:** Parallelism is configured in **suite XML**: `parallel="methods"|"tests"|"classes"` and `thread-count="n"`. No code change needed; same classes can run in parallel in one suite and sequentially in another.

So: **TestNG makes parallel vs sequential a suite-level choice** via XML.

---

## 8. Suite and XML Configuration

- **JUnit 5:** No standard “suite XML.” Suites are usually defined by selecting classes/packages/tags in build (Maven/IDE) or via `@Suite` (JUnit 5.8+).
- **TestNG:** **testng.xml** is central: define which tests run, parameters, parallel setting, listeners, and groups. Very useful for different “flavors” (smoke, regression, integration) without code changes.

---

## 9. Reports

- **Both:** Maven Surefire produces `target/surefire-reports/` (TXT/XML).
- **TestNG:** Additional HTML report (e.g. `test-output/index.html`) with pass/fail/skip, groups, and times when run through TestNG.
- **JUnit 5:** No extra HTML by default; use Surefire or third-party (e.g. Allure, custom) for richer reports.

---

## 10. When to Use Which

### Prefer **JUnit 5** when:

- You want the de facto standard for unit tests in Java.
- You integrate with Spring (e.g. `@SpringBootTest`), Mockito, or tools that assume JUnit.
- You need simple tests, parameterized tests with in-code data, and tags.
- You don’t need method/group dependencies or XML-driven suites.

### Prefer **TestNG** when:

- You need **dependency between tests** (e.g. login → navigate → verify).
- You want **suite and parameter configuration in XML** (different envs, datasets, or run profiles).
- You want **built-in parallel execution** controlled by XML (methods/classes/tests).
- You do **integration or UI automation** (e.g. Selenium) with groups (smoke/regression) and reports.
- You want **one framework** that covers unit + integration + suite organization.

### Use **both** (as in this project) when:

- You have existing JUnit tests and want to add TestNG for new automation/suites.
- You want to compare behavior or migrate gradually.
- Different subprojects or teams use different frameworks.

---

## 11. Running Both in This Project

- **All tests (TestNG + JUnit):**  
  `mvn test`  
  Surefire will run both TestNG and JUnit 5 tests.

- **Only TestNG (XML suite):**  
  `mvn test -Ptestng-xml`  
  Only the TestNG suite in `testng.xml` runs (JUnit tests are not included in that run).

- **Only JUnit class:**  
  `mvn test -Dtest=JUnitComparisonExample`

- **Only TestNG class:**  
  `mvn test -Dtest=TestNGHooksExample`

---

## 12. Quick Reference

| Feature | JUnit 5 | TestNG |
|--------|---------|--------|
| Run one test | `@Test` | `@Test` |
| Before all (suite-like) | `@BeforeAll` | `@BeforeSuite` |
| Before each | `@BeforeEach` | `@BeforeMethod` |
| After each | `@AfterEach` | `@AfterMethod` |
| After all | `@AfterAll` | `@AfterSuite` |
| Disable | `@Disabled` | `@Test(enabled = false)` |
| Order | `@Order(n)` | `@Test(priority = n)` |
| Dependencies | ❌ | `dependsOnMethods`, `dependsOnGroups` |
| Parameters (XML) | ❌ | `@Parameters` + testng.xml |
| Data-driven | `@ParameterizedTest` + sources | `@DataProvider` |
| Groups/tags | `@Tag` | `@Test(groups = "x")` |
| Parallel | Engine config | XML `parallel` + `thread-count` |
| Suite definition | Build / @Suite | testng.xml |
| Assertions | `Assertions.*` | `Assert.*` |
| Expected exception | `assertThrows` | `expectedExceptions` |

For detailed TestNG usage in this project, see **TESTNG_USAGE.md**.
