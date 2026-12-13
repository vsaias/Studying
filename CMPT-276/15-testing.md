# Software Testing
The main point of testing software is to **verify** that all parts of the software successfully does what it is **intended** to do. 

Testing code helps to **catch bugs** early on preventing problems ever reaching production and end user clients. 

Most commonly, software testing is done using **test cases**.

# Unit Testing
In unit testing, software is broken down into its *smallest* **testable** components (such as classes and functions). All small, fundamental components are tested in isolation, validating they all yield expected results.

# Integration Testing
In integration testing, the behaviour of software **interfaces*** and the **interactions** between connected interfaces are tested, validating all interactions yield expected results. 

## Interface
In integration testing, an interface describes two modules that connect and interact with each other. Usually, interactions involving passing variables and other data.

## What is a Test Case?
A **test case** is a documented, *specific set* of preconditions, inputs, execution steps, and the test's expected result. Test cases are used to *verify* a specific software **requirement** or **functionality**.

### Why Write Test Cases?
As mentioned, writing test cases is a structural way to validate software functionality. It is an *efficient* and *organized* way to test for expected behaviours of software, but more importantly––also test the **edge case** behaviours of software. 

For example: If new functionalities are introduced to a software, it is easier to test using  it successfully

Answer: Pinpointing exactly where in the code the error(s) happened would be difficult.

Trying to come up with helpful test cases can be difficult, but they prove to be a useful, **organized** way to test software.

### Writing a Test Case
every Test Case should accomplish
* **Test Case ID / Signature:** A unique identifier/name so each test case is easily trackable.
- Examples: `bool validInputReturnsLoggedIn()`, `bool invalidInputReturnsErrorMessage()`

* **Preconditions:** What events, states, and conditions *need* to happen (or must be true) **before** a test case executes.
- Example: To attempt to log in, the program must **not** already in a `loggedIn` state.

* **Test Steps:** The sequential actions a test case must do for the test case to run as expected.
- Example: for `validInputReturnsLoggedIn()` test case:
    1. Enter a valid `Email` string into `Email` field.
    2. Enter the valid password for this `Email`.
    3. Click on Sign-In: 

* **Test Data:** Specifies the input values required for execution.
- Using example from **Test Steps**:
    1. Type `sfu1965@sfu.ca` into the `Email` field. 
    2. Type the valid password for `sfu1965@sfu.ca` into the Password field (`testTest123!`).
    3. Select the "Sign In" button.

* **Expected Results:** The expected outcome from doing the specified test steps and test data.
- Example from **Test Steps** and **Test Data**:
    1. **Expected:** No validation errors occur (e.g., does not throw `NotValidEmail` Exception).
    2. **Expected:** Characters are masked.
    3. **Expected:** State changes to "Logged In", and User is directed to the home page.

* **Actual Result:** The actual events that happen when a test case is executed.
## Reasons to Do Software Testing
* **Catch Defects Early:** Detecting defects early or before software release reduces the cost of fixing.
* **Software Reliability:** Having minimal bugs improves user experience and reliability.
* **Verify Logic**: Code logically produces expected outputs.

# The Difficulty of Software Testing
Most software are full of hidden **dependencies**, **edge cases**, and changing requirements.

## Dependencies
Code dependencies are code, libraries, modules, framework, or external services that a program **relies** on to build or run properly. 

Dependencies can be **internal** or **external**, based on who *owns* or *maintains* the dependency relative to the software.

**Internal Dependencies:** Code or data written and maintained within the selected specific software or owned by the software organization.

**External Dependencies:** Code, services, or data outside a software that is maintained by a third party.

## Edge Cases
In programming, **edge cases** are rare, extreme, or boundary conditions where a program's normal assumptions can break. Edge cases sit at the outer limits of inputs, data structures, or operating states rather than the everyday, `happy path`.

### Examples
* **Empty or null inputs**
    `arr[]`, `String ""`, `0` or `null` when a function expects positive numbers.

* **Boundary indexes**
    Accessing index `-1`, off-by-one bugs; `arr` of size `15`, but check from `i = 0; i <= 15`. 
    Error: `arr` is only accessible up to `arr[14]`.


### The `Happy Path` Test Case: 
The `Happy Path` is the ideal, default flow where everything goes right, inputs are valid, and **dependencies** work normally.

### The `Unhappy Path` Test Case:
The `Unhappy Path` is flawed, unwanted flow where there are bad or missing inputs, unexpected user actions, edge cases, or external failures.

# Methods of Software Testing
"Software testing can be classified based on execution approach, testing objectives, knowledge of internal implementation, and testing levels." [[GeeksforGeeks]](https://www.geeksforgeeks.org/software-testing/software-testing-basics/)


Below are the two main ways explaing *how* to do software testing.

## 1. Manual Testing
Testers check software functionality without using **automated** scripts. This relies on human *observation* and *interaction*.

### Example:
In a program with a login page, a tester enters valid and invalid credentials to test and verify the application's response.

## 2. Automation Testing
Testers use scripts and testing tools to perform [**predefined**](0-keyword-dictionary.md#Predefined-Code) tests automatically. It is suitable for repetitive testing and [regression](0-keyword-dictionary.md#Regression) testing. 

### Example:
An automated script tests multiple login scenarios and verifies the results against **expected** outcomes.




