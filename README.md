# Comprehensive Maven Java Version Import Tests

## Overview
This is a complete test suite for verifying how IntelliJ IDEA imports Maven Java language levels in various configuration scenarios.

## Test Structure

```
maven_comprehensive_tests/
├── pom.xml (parent)
├── scenario1-parent-properties/       (Java 17 - inherited from parent)
├── scenario2-plugin-release/          (Java 21 - explicit plugin release)
├── scenario3-plugin-source-target/    (Java 11 - explicit source/target)
├── scenario4-child-override/          (Java 21 - overrides parent's 17)
├── scenario5-profile-jdk/             (Java 21 - activated by JDK profile)
├── scenario6-plugin-management/       (Java 17 - from pluginManagement)
├── scenario7-java-version-property/   (Java 17 - via ${java.version})
├── scenario8-no-config/               (Default - no explicit config)            
```

## Test Matrix

| Scenario | Config Method | Expected Java | Test Focus |
|----------|--------------|---------------|------------|
| 1        | Parent `<properties>` with `maven.compiler.release` | 17 | Inheritance from parent properties |
| 2        | Child `<plugin>` with `<release>` | 21 | Explicit plugin release parameter |
| 3        | Child `<plugin>` with `<source>`/`<target>` | 11 | Explicit plugin source/target |
| 4        | Child overrides parent properties | 21 | Override: parent=17, child=21 |
| 5        | Profile activated by JDK | 21 | JDK-activated profile (when JDK=21) |
| 6        | Parent `<pluginManagement>` | 17 | Inheritance from pluginManagement |
| 7        | Parent `<java.version>` property | 17 | Property indirection (${java.version}) |
| 8        | No configuration | System default | Fallback to project SDK |

## How to Test

### Prerequisites
1. Install multiple JDKs: 17, 21
2. Configure them in IDEA: Settings → Build → Build Tools → Maven → SDKs

### Import Project
1. Open IntelliJ IDEA
2. File → New → Project from Existing Sources
3. Select `.../maven_comprehensive_tests/pom.xml`
4. Choose "Maven" as project type
5. Wait for Maven indexing to complete

### For Each Scenario

#### Step 1: Check Project Structure
- Press `Cmd + ;` (Project Structure)
- Select the module in left panel
- Go to "Sources" tab
- **Record the "Language level" dropdown value**

#### Step 2: Check Compiler Settings  
- Press `Cmd + ,` (Settings)
- Navigate to: Build → Build Tools → Maven → Build
- Or: Languages & Frameworks → Java → Compiler
- **Record the bytecode version**

#### Step 3: Check Code Features
- Open the module's Java file (e.g., `Scenario1.java`)
- Check if version-specific syntax is highlighted correctly
- **Record if IDEA accepts/rejects the code**

#### Step 4: Maven Compile
- In Maven tool window: Lifecycle → compile
- **Record if compilation succeeds**

### Expected Results

| Scenario | Expected Language Level | Should Compile | Key Test |
|----------|------------------------|----------------|----------|
| 1        | 17 | ✓ | Inherits from parent |
| 2        | 21 | ✓ | Explicit plugin wins |
| 3        | 11 | ✓ | Source/target method |
| 4        | 21 (NOT 17) | ✓ | Override works |
| 5        | 21 (if profile active) | ✓ | Profile activation |
| 6        | 17 | ✓ | pluginManagement inheritance |
| 7        | 17 | ✓ | Property indirection |
| 8        | System default | ✓ | Falls back to project SDK |

## Critical Test Cases

### Test 1: Basic Inheritance (Scenario 1)
**Tests**: Does IDEA read `maven.compiler.release` from parent properties?
**Expected**: Module shows Java 17
**Bug if**: Module shows different version or doesn't compile

### Test 2: Explicit Plugin (Scenario 2, 3)
**Tests**: Does IDEA respect explicit plugin configuration?
**Expected**: Scenario 2 shows 21, Scenario 3 shows 11
**Bug if**: IDEA ignores plugin config, uses parent instead

### Test 3: Override (Scenario 4)
**Tests**: Can child override parent settings?
**Expected**: Module shows Java 21 (not parent's 17)
**Bug if**: Module shows 17 (override ignored)

### Test 4: Profile Activation (Scenario 5)
**Tests**: Does IDEA respect JDK-activated profiles?
**Setup**: Toggle profile in Maven tool window
**Expected**: When profile active → 21, when inactive → 17
**Bug if**: Profile setting ignored

### Test 5: pluginManagement (Scenario 6)
**Tests**: Does child inherit from parent's pluginManagement?
**Expected**: Module shows Java 17
**Bug if**: pluginManagement ignored

### Test 6: Property Indirection (Scenario 7)
**Tests**: Does IDEA resolve ${java.version} property?
**Expected**: Module shows Java 17
**Bug if**: Property not resolved

### Test 7: No Config (Scenario 8)
**Tests**: What does IDEA do with no explicit config?
**Expected**: Uses project SDK default
**Bug if**: Shows unexpected version

## Precedence Testing

### Test: release vs source/target
If a module has BOTH `<release>` and `<source>`/`<target>`, release should win.

### Test: Child vs Parent
When child defines version, it should override parent's version.

### Test: Plugin vs Properties
When both plugin configuration and properties exist, plugin configuration should win.


## Profile Testing (Scenario 5)

To test profile activation:

1. Open Maven tool window
2. Expand "Profiles"
3. Toggle "java21-profile" checkbox
4. Click "Reload All Maven Projects"
5. Check if language level changes between 17 (profile off) and 21 (profile on)

## Quick Reference

### Configuration Methods Covered
1. ✓ Parent `<properties>` with `maven.compiler.release`
2. ✓ Parent `<properties>` with `maven.compiler.source/target`
3. ✓ Child `<plugin>` with `<release>`
4. ✓ Child `<plugin>` with `<source>`/`<target>`
5. ✓ Child overriding parent properties
6. ✓ Profile-based configuration (JDK-activated)
7. ✓ Parent `<pluginManagement>` inheritance
8. ✓ Property indirection (`${java.version}`)9
9. ✓ No explicit configuration (fallback)

### Hierarchy Scenarios Covered
- ✓ Simple inheritance (parent → child)
- ✓ Child override (parent=17, child=21)
- ✓ pluginManagement inheritance
- ✓ Profile-based configuration
- ✓ Property-based indirection

## Common Issues to Look For

1. **Inheritance not working**: Child doesn't get parent's version
2. **Override ignored**: Child's version not applied
3. **Profile not activated**: JDK profile doesn't trigger
4. **pluginManagement ignored**: Child doesn't inherit from pluginManagement
5. **Property not resolved**: ${java.version} not expanded
6. **Caching issues**: Changes not reflected until reimport
7. **Precedence wrong**: Wrong config wins when multiple present


This comprehensive suite tests virtually all ways Maven can configure Java versions and how IDEA should import them
