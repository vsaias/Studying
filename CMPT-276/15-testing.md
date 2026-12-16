# Software Testing
Software testing is an **empirical technical investigation**. The main point of testing software is to [validate](glossary.md#validation) and/or [verify](glossary.md#verification) software. In other words, **testing seeks to help **identify bugs** in the current program**. 

## Dijkstra’s Curse: "Testing can only show the *presence* of bugs, never their *absence*."
**Testing is not a proof that software is bug-free.** Testing only verifies behavior for a **specific**, *finite* subset of inputs, events, and states—–not all possible combinations. Because exhaustive testing is practically impossible in real-world software engineering, **passing tests** only confirms that the system works for the scenarios you tested, leaving untested [edge cases](glossary.md#edge-case) or unimplemented requirements exposed.

**In other words, you can only find where *current* bugs exist in the scenarios you provided, not all the possible program scenerios you *haven't* (and can't) provided**.

## Faults, Failures and Errors
- **Fault:** A flaw or defect in the system (i.e., bugs).

- **Failure:** An observable incorrect [behaviour](glossary.md#behaviour) that is triggered by a **fault**.

- **Error:** A human mistake that causes an unexpected outcome and/or produces an incorrect result.

*An **error** creates a **fault** in the code, which can result in a **failure**.*

# Test Partitions (Equivelance Classes)
Test partitions (or equivalence classes) are groups of input values that a software is expected to handle in the same way.

Example: If `int = -5` fails an age check, other negative numbers will likely fail too. (-inf, 0).

**Testing one value in each partition group is enough to prove**. 
## Reasons to Do Software Testing
* **Catch Defects Early:** Detecting defects early or before software release reduces the cost of fixing.
* **Software Reliability:** Having minimal bugs improves user experience and reliability.
* **Verify Logic**: Code logically produces expected outputs.

# The Difficulty of Software Testing
**The cost of inadequate testing was estimated to be $312 billion per year (2013)!**

Consider how software programs grow and change over time. It is never certain that newly implemented or refactored [functionalities](glossary.md#functionality) will not break existing tests or cause software [regression](glossary.me#Regression). This makes newly writing (or rewriting) tests a streinous and costly process! 

Also, take into consideration any **hidden** software **dependencies** and **edge cases**!

Thankfully, there are step-by-step methods we can follow that make software testing more approachable and organized. 

# Methods of Software Testing
"Software testing can be classified based on execution approach, testing objectives, knowledge of internal implementation, and testing levels." [GeeksforGeeks](https://www.geeksforgeeks.org/software-testing/software-testing-basics/)

# *How* to Start Testing
There are two fundamental ways you can test a software:

## 1. Automated Testing
Testers use scripts and testing tools to automatically perform [**predefined**](0-keyword-dictionary.md#Predefined-Code) tests. It is suitable for repetitive testing and [regression](0-keyword-dictionary.md#Regression) testing. 

### Example:
A script can automatically run tests using a provided list log-in details, verifying and storing each result in a document.

## 1. Manual Testing
Testers check software functionality without using **automated** scripts, instead relying on human *observation* and *interaction*.

### Example:
In a program with a login page, a tester can just enter valid and invalid credentials to test and verify the application's response.

# Testing Tactics
## 1. Functional *('black box')*
- [specifications](glossary.md#specifications)-driven, **not** code-driven.
- Tests cover as much specified behaviour as possible.

### When to Do Functional Tests?
During the **early design phase** (requirements and planning) of your software. 

### Why?
- It is great for catching **missing logic**
    - It reveals missing specifications (rules or cases were simply forgotten).
    - It can catch **additional** specifications **needed** (some steps or cases were unhandled).
- Functional Testing Applies at all **granularity levels** (all system sizes)
    - Unit tests, integration tests, system tests, regression tests.

### A Chaotic Functional Technique: Random Testing
- Uses randomly generated, independent inputs or actions to test a program. 
- By inputting arbitrary data, it checks whether the outputs match the specifications, or if the system crashes.
    - **Avoid designer bias and treat all inputs as equally valuable!** 

**However, it is not useful!** Random testing is not great for **targeted** coverage. It can easily miss [edge cases](glossary.md#edge-case), or even typical cases. 

**Always initially test software using **Systemic Approaches**.**

### A Systemic Functional Technique: Specification-Based [Partition Testing](#systemic-approaches)
- Partitions: **Exclusively** from the software specification, requirements, or user stories.


## Systemic Approaches
### Partition Testing (Applicable to Black or White Box Testing)
- Testing input space is separated into "partitions", whose union is the entire space.
- Test cases are developed for each 'partition' seperately.
- partitions derived from specifications, code structure, o`r data types.
    - **Example:** `int a; a > 18 && a <= 30` What are the partition spaces of `a`?
        - Partition 1: Valid range of `a`: `[19, 30]`, a is an integer.
        - Partion 2: Lower Bound, Invalid values of `a`: (-inf, 18]
        - Partion 3: Upper Bound, Invalid values of `a`: (30, inf]


## The JUnit Framework
- A standard testing [framework](glossary.md#framework) to write automated tests for Java
    - **Test classes:** make Test classes for each **production** class. i.e., `Entity.java` -> `EntityTest.java`.
    - **Test** <b>[methods](glossary.md#method)</b>: all [test methods](#test-methods) must have `@Test` annotation and return type `void`.
        - to use `@Test`, import `org.junit.jupiter.api.Test`


## Test Methods
In a test [method](glossary.md#method):
1. **Execute** code you want to test
2. **Check** result is an **expected** output.
    - use [assertions](#assertions) to check the result.

## Assertions
Static utility methods in `org.junit.jupiter.api.Assertations`, **which are used in writing tests**.

Examples: `assertEquals(expected, actual)`, `assertTrue(condition)`, `assertFalse(condition)`

# 2. Structural *('white box')*
- Tests based on *code*.
- Tests cover as much **implemented** behaviour as possible.

# Categorizing Software Tests: 
## Unit Testing
In unit testing, software is broken down into its *smallest* **testable** components (i.e., functions and methods). All fundamental components are then tested in isolation to verify they yield expected results.

WHen to Do: **(Verifying)[glossary.md#verification] software [behaviour](glossary.md#behaviour) at the internal level.** 

## Integration Testing
In integration testing, the behaviour of interactions between connected [modules](glossary.md#module) (which happen through ***interfaces**) are tested to verify that all interactions yield expected results. 

When to Do: **(Verifying)[glossary.md#verification] [system](glossary.md#system) [behaviour](glossary.md#behaviour) at the internal level.** 

### Interface
In integration testing, an interface is the **shared boundary** between modules, allowing them to share information and **interact** with each other. These interactions include a module making a function call to another module's method, and passing variables or other data from module-to-module.

## System Testing
In system testing, the entire software is tested from the perspective of an end-user to validate all system [functionalities](glossary.md#functionality) and the system's performance. 


When to Do: **[Validating][glossary.md#validation] system behaviour at the external level.**

# How to Start Testing Code

# Test Design vs. Test Execution

## Test Designing
Planning how to test a system by defining test conditions, cases, inputs, and expected results.
- Usually done by people.
- Ask: What is everything we want to test?

## Test Execution
Running [designed tests](#test-designing) against the software and recording outcomes.

## Test Cases
A **test case** isolates **a [unit](glossary.md#unit)** of the software, typically a [functionality](glossary.md#functionality) or requirement––and depends on a *specific set* of preconditions, inputs, execution steps. Test cases are usually implemented as [methods](glossary.md#method), and are a great way to test that newly implemented functionalities works in isolation. 

Additionally, test case methods make testing a quick, **repeatable** process––creating an efficient way to continuously check for software [regressions](glossary.md#regression).

### Why Write Test Cases?
Test cases validate that all new, refactored, and existing [functionalities](glossary.md#functionality) work as expected without introducing [regressions][glossary.md#regression]. They also provide an organized way to verify both the typical input and **edge case** behaviours of a software [function](glossary.md#function). 

**However, writing** <u><b>good</b></u> **test cases in practice can be quite difficult!**


**Question:** In a software application, a functionality is changed to better fit requirements and user needs. However, previously written assertation test case methods have not yet been reimplemented, but you consider if you should execute the previous tests or not. Should you do it? Why or why not?

**Answer:** 
<details> 
    <summary>Click to Reveal</summary>
    Yes, always test the previous cases because it can quickly identity problems like code [regression](glossary.md#regression) and outdated tests!
</details>


## Writing **Good** Test Cases
Writing test [methods](glossary.md#method) that lack organization and structure will ultimately make future maintainance and testing more *challenging*. 

Always **carefully** consider **how** each test case is written, and **how many** test cases are required for each software [unit](glossary.md#unit). 

**Before writing, ask yourself:** Is this test case verifying a **new** software [functionality](glossary.md#functionality)?
- **If it is:** Write a new test case and ensuring it has all the proper components [below](15-testing.md#Twat-Case-Components).
- **Otherwise**: Ask yourself, have **all** the possible behaviours of this functionality been tested?
    - In other words, are both **typical input** and **edge case** behaviours covered?

### Components of Good Test Cases
* **Test Case ID / Description:** A unique identifier/name so each test case is easily trackable.
- Examples: `bool validInputReturnsLoggedIn()`, `bool invalidInputReturnsErrorMessage()`

* **Pre/Post conditions:** What events, states, and conditions *must* be satisfied **before and after** a test case executes.
- Example: To attempt to log in, the program must **not** already in a `loggedIn` state.

* **Test Steps:** The step-by-step actions a test case must perform.
- Example: for `validInputReturnsLoggedIn()` test case, the method must:
    1. Enter a valid `Email` string into `Email` field.
    2. Enter the valid password for this `Email`.
    3. Click on Sign-In: 

* **Test Data:** Specify the input values required for execution.
- Using example from **Test Steps**:
    1. Type `sfu1965@sfu.ca` into the `Email` field. 
    2. Type the valid password for `sfu1965@sfu.ca` into the Password field (`testTest123!`).
    3. Select the "Sign In" button.

* **Expected and Actual Results:** The **expected** outcomes returned after exeucution. 
- Example from **Test Steps** and **Test Data**:
    1. **Expected:** No validation errors occur (e.g., does not throw `NotValidEmail` Exception).
    2. **Expected:** Characters are masked.
    3. **Expected:** State changes to "Logged In"
    4. **Expected** User is directed to the home page.

* **Actual Result:** The **actual** outcomes returned after excution.
- Example from **Test Steps** and **Test Data**:
    1. **Expected:** No validation errors occured.
    2. **Expected:** All characters were masked.
    3. **Unexpected:** State **did not** change to "Logged In".
    4. **Expected:** User was directed to the home page.

### `Happy Path` Test Cases: 
A `Happy Path` is an ideal, default flow where everything goes right, inputs are valid, and **dependencies** work normally.

### `Unhappy Path` Test Cases:
An `Unhappy Path` is a flawed, unwanted flow where there are bad or missing inputs, unexpected user actions, edge cases, or external failures.

# Formal Verification
Formal verification is a way to mathematically prove or disprove that a hardware or software system behaves according to its rules across all possible scenarios. Instead of running a handful of test cases and hoping for the best, it uses formal logic and math to check every possible state or input path.
