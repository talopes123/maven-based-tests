# Maven Java Version Import - Test Results


## Scenario 1: Parent Properties (Java 17)

**Configuration:**
- Parent POM: `maven.compiler.release=17` in `<properties>`
- Child POM: Inherits (no explicit config)
- Expected Java Version: 17

**Test Results:**

| Test | Expected | Actual        | Pass/Fail |
|------|----------|---------------|-----------|
| Project Structure → Language Level | 17 | 17            | Pass      |
| Compiler → Target Bytecode | 17 | 17            | Pass      |
| Code Syntax (text blocks) | No errors | No errors     | Pass      |
| Maven Compile | BUILD SUCCESS | BUILD SUCCESS | Pass      |

**Overall Status**: PASS

---

## Scenario 2: Plugin Release (Java 21)

**Configuration:**
- Child POM: Explicit `<plugin>` with `<release>21</release>`
- Expected Java Version: 21

**Test Results:**

| Test | Expected | Actual        | Pass/Fail |
|------|----------|---------------|-----------|
| Project Structure → Language Level | 21 | 21            | Pass      |
| Compiler → Target Bytecode | 21 | 21            | Pass      |
| Code Syntax (record patterns) | No errors | No errors     | Pass      |
| Maven Compile | BUILD SUCCESS | BUILD SUCCESS | Pass      |

**Overall Status**: PASS

---

## Scenario 3: Plugin Source/Target (Java 11)

**Configuration:**
- Child POM: Explicit `<plugin>` with `<source>11</source>` and `<target>11</target>`
- Expected Java Version: 11

**Test Results:**

| Test | Expected | Actual        | Pass/Fail | 
|------|----------|---------------|-----------|
| Project Structure → Language Level | 11 | 17            | Fail      |
| Compiler → Target Bytecode | 11 | 17            | Fail      |
| Code Syntax (var in lambda) | No errors | No errors     | Pass      |
| Maven Compile | BUILD SUCCESS | BUILD SUCCESS | Pass      |

**Overall Status**: FAIL

---

## Scenario 4: Child Override (Java 21)

**Configuration:**
- Parent POM: `maven.compiler.release=17`
- Child POM: Overrides with `maven.compiler.release=21`
- Expected Java Version: 21 (NOT 17)

**Test Results:**

| Test | Expected | Actual        | Pass/Fail |
|------|----|---------------|-----------|
| Project Structure → Language Level | 21 | 21            | Pass      |
| Compiler → Target Bytecode | 21 | 21            | Pass      |
| Code Syntax (record patterns) | No errors | No errors     | Pass      |
| Maven Compile | BUILD SUCCESS | BUILD SUCCESS | Pass      |

**Overall Status**: PASS

---

## Scenario 5: Profile JDK (Java 21 or 17)

**Configuration:**
- Profile: `java21-profile` activated when JDK=21
- Expected: 21 when profile active, 17 when inactive

**Test Results (Profile ACTIVE):**

| Test                              | Expected | Actual        | Pass/Fail |
|-----------------------------------|----------|---------------|-----------|
| Project Structure → Language Level | 21 | 21            | Pass      |
| Compiler → Target Bytecode        | 21 | 21            | Pass      |
| Code Syntax (record patterns)     | No errors | No errors     | Pass      |
| Maven Compile                     | BUILD SUCCESS | BUILD SUCCESS | Pass      |

**Test Results (Profile INACTIVE):**

| Test                              | Expected      | Actual        | Pass/Fail |
|-----------------------------------|---------------|---------------|-----------|
| Project Structure → Language Level | 17            | 17            | Pass      |
| Compiler → Target Bytecode        | 17            | 17            | Pass      |
| Code Syntax (record patterns)     | Errors shown  | Errors Shown  | Pass      |
| Maven Compile                     | BUILD SUCCESS | BUILD SUCCESS | Pass      |

**Overall Status**: PASS 

---

## Scenario 6: Plugin Management (Java 17)

**Configuration:**
- Parent POM: `<pluginManagement>` with `<release>17</release>`
- Child POM: Applies plugin (inherits config)
- Expected Java Version: 17

**Test Results:**

| Test | Expected | Actual        | Pass/Fail |
|------|----------|---------------|---------|
| Project Structure → Language Level | 17 | 17            | Pass    |
| Compiler → Target Bytecode | 17 | 17            | Pass    |
| Code Syntax (text blocks) | No errors | No errors     | Pass    |
| Maven Compile | BUILD SUCCESS | BUILD SUCCESS | Pass    |

**Overall Status**: PASS

---

## Scenario 7: Java Version Property (Java 17)

**Configuration:**
- Parent POM: `<java.version>17</java.version>`
- Child POM: Uses `${java.version}` in plugin config
- Expected Java Version: 17

**Test Results:**

| Test | Expected | Actual        | Pass/Fail |
|------|----------|---------------|-----------|
| Project Structure → Language Level | 17 | 17            | Pass      |
| Compiler → Target Bytecode | 17 | 17            | Pass      |
| Code Syntax (text blocks) | No errors | No errors     | Pass      |
| Maven Compile | BUILD SUCCESS | BUILD SUCCESS | Pass      |

**Overall Status**: PASS

---

## Scenario 8: No Config (System Default)

**Configuration:**
- No explicit Java version configuration
- Expected: Falls back to project SDK´

**Environment:**
- System Default JDK: 21.0.8
- IDEA Project SDK: 21
- Parent POM: 17

**Test Results:**

| Test | Expected | Actual        | Pass/Fail | Notes |
|------|----------|---------------|-----------|-----|
| Project Structure → Language Level | [System default] | 17            | Pass      | Inherits from parent    |
| Compiler → Target Bytecode | [System default] | 17            | Pass      |  Matches parent POM    |
| Maven Compile | BUILD SUCCESS | BUILD SUCCESS | Pass      |     |

**Overall Status**: PASS 

---

## Summary

| Scenario                  | Expected Java | Status | Issues Found                                                                                                                                  |
|---------------------------|---------------|--------|-----------------------------------------------------------------------------------------------------------------------------------------------|
| 1 - Parent Properties     | 17 | Passed |                                                                                                                                               |
| 2 - Plugin Release        | 21 | Passed |                                                                                                                                               |
| 3 - Plugin Source/Target  | 11 | Failed | IntelliJ IDEA does not correctly import the explicit `<source>11</source>` and `<target>11</target>` configuration from maven-compiler-plugin |
| 4 - Child Override        | 21 | Passed |                                                                                                                                               |
| 5 - Profile JDK           | 21/17 | Passed |                                                                                                                                               |
| 6 - Plugin Management     | 17 | Passed |                                                                                                                                               |
| 7 - Java Version Property | 17 | Passed |                                                                                                                                               |
| 8 - No Config             | Default | Passed |                                                                                                                                               |

**Total Scenarios**: 8  
**Passed**: 7 
**Failed**: 1  

---

## See BUG_REPORTS.md for identification and description of all the Bugs Found
