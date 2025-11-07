# Maven Java Version Import - Bug Reports

This document contains detailed bug reports for issues found during testing.

---

## Bug Report Template

## Bug #1: Source/Target Configuration Ignored - Shows Wrong Java Version

**Scenario**: Scenario 3 - Plugin Source/Target

### Description

IntelliJ IDEA does not correctly import the explicit `<source>11</source>` and
`<target>11</target>` configuration from maven-compiler-plugin. Multiple IDEA
settings show Java 17 instead of Java 11, including the Project Structure
language level and compiler bytecode target. The module's explicit configuration
is completely ignored, and IDEA appears to use the parent POM's Java 17 setting
instead.

### Environment
- **IntelliJ IDEA Version**: 2025.2.3
- **Maven Version**: 3.9.11
- **JDK Installed**: 21.0.8
- **macOS Version**: 14.6

### Steps to Reproduce
**Check 1: Language Level**
1. Open Project Structure (Cmd + ;)
2. Select module scenario3-plugin-source-target in left panel
3. Click "Sources" tab
4. Check "Language level" dropdown

*Check 2: Bytecode Version**
7. Open Settings (Cmd + ,)
8. Navigate to: Build, Execution, Deployment → Compiler → Java Compiler
9. Find `scenario3-plugin-source-target` in the table
10. Observe: Target bytecode version shows 17 (should be 11)
...

### Expected Behavior

1. **Project Structure → Sources → Language Level**:
    - Should show: **11 - Local variable syntax for lambda parameters**

2. **Settings → Java Compiler → Target Bytecode Version**:
    - Should show: **11**

### Actual Behavior
**Multiple IDEA settings show incorrect Java 17 instead of Java 11:**

1. **Project Structure → Sources → Language Level**:
    - Shows: **17 - Sealed types, patterns, records** (incorrect)
    - Should show: **11 - Local variable syntax for lambda parameters**

2. **Settings → Java Compiler → Target Bytecode Version**:
    - Shows: **17** (incorrect)
    - Should show: **11**

Possibly inheriting Java 17 from parent POM instead


```
