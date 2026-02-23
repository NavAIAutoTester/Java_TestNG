# java_testng – TestNG Automation Examples

Maven-based Java project demonstrating **TestNG** features: hooks, annotations, prioritization, parallel execution, parameterized tests, XML-based execution, assertions, dependency tests, and reports. Includes JUnit 5 examples for comparison.

---

## Project structure

```
java_testng/
├── pom.xml
├── README.md
├── docs/
│   ├── TESTNG_USAGE.md      # TestNG usage guide
│   └── JUNIT_VS_TESTNG.md   # JUnit vs TestNG comparison
├── src/
│   ├── main/java/navaneeth/
│   │   └── App.java                    # Sample app under test
│   └── test/
│       ├── java/navaneeth/
│       │   ├── TestNGHooksExample.java
│       │   ├── TestNGPriorityExample.java
│       │   ├── TestNGParallelExample.java
│       │   ├── TestNGParameterizedExample.java
│       │   ├── TestNGAssertionsExample.java
│       │   ├── TestNGDependencyExample.java
│       │   └── JUnitComparisonExample.java
│       └── resources/
│           ├── testng.xml              # Main TestNG suite
│           └── testng-parallel.xml     # Parallel execution suite
```

---

## Quick start

### Prerequisites

- JDK 21+
- Maven 3.6+

### Build

```bash
cd java_testng
mvn clean compile
```

### Run all tests (TestNG + JUnit)

```bash
mvn test
```

### Run only TestNG suite (XML-based)

```bash
mvn test -Ptestng-xml
```

### Run TestNG parallel suite

```bash
mvn test -Ptestng-parallel
```

### Run a specific TestNG class

```bash
mvn test -Dtest=TestNGHooksExample
```

### Run a specific JUnit class

```bash
mvn test -Dtest=JUnitComparisonExample
```

### Run TestNG via CLI (standalone)

```bash
# Build first
mvn clean test-compile dependency:copy-dependencies -DincludeScope=test -DoutputDirectory=target/test-lib

# Run TestNG with suite file (Windows use ; instead of :)
java -cp "target/test-classes:target/classes:target/test-lib/*" org.testng.TestNG src/test/resources/testng.xml
```

On Windows (PowerShell):

```powershell
java -cp "target/test-classes;target/classes;target/test-lib/*" org.testng.TestNG src/test/resources/testng.xml
```

---

## Reports

- **Maven Surefire**: `target/surefire-reports/` (TXT, XML).
- **TestNG HTML**: When tests run through TestNG, `test-output/` (or path set by your listeners) contains the TestNG report (e.g. `index.html`).

---

## Documentation

- **[docs/TESTNG_USAGE.md](docs/TESTNG_USAGE.md)** – TestNG usage: annotations, hooks, priority, parallel, parameters, DataProvider, XML, assertions, dependencies, reports, CLI.
- **[docs/JUNIT_VS_TESTNG.md](docs/JUNIT_VS_TESTNG.md)** – JUnit vs TestNG comparison and when to use which.

---

## Summary of examples

| Topic              | Class / File                  | Description                          |
|--------------------|-------------------------------|--------------------------------------|
| Hooks & annotations| `TestNGHooksExample`          | @BeforeSuite, @AfterSuite, @BeforeMethod, etc. |
| Priority           | `TestNGPriorityExample`       | @Test(priority = n)                  |
| Parallel           | `TestNGParallelExample`       | Run with `testng-parallel.xml`       |
| Parameters         | `TestNGParameterizedExample`  | @Parameters + @DataProvider          |
| XML execution      | `testng.xml`, `testng-parallel.xml` | Suite and test configuration   |
| Assertions         | `TestNGAssertionsExample`     | Assert.*, expectedExceptions         |
| Dependencies       | `TestNGDependencyExample`     | dependsOnMethods, dependsOnGroups   |
| JUnit comparison   | `JUnitComparisonExample`      | JUnit 5 lifecycle and assertions     |

---

**GroupId:** `navaneeth`  
**ArtifactId:** `java_testng`  
**Version:** `1.0-SNAPSHOT`
