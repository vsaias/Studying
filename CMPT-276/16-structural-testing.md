# Structural-Based Testing
- **Source code**-driven testing.

## Test Coverage
<a name="test-coverage"></a>

* Test coverage is **typically described as a percentage**––highlighting the amount of **production code** that is exercised (i.e., executed) by your tests. 

### Aiming for High Coverage
**In whichever way you test**, it is important to <u><b>always</b></u> have a **high** or **near 100%** test coverage. Having a high test coverage prevents [statements](glossary.md#statement) and conditions from remaining **unexecuted**––which *[can](#what-high-coverage-is-not)* detect issues such as unexpected errors, production bugs, and [code regression](glossary.md#regression).

### What High Coverage Is Not
**Having a high test coverage is *not* a reliable indicator of a test suite's effectiveness!** 
* **Just because all statements or conditions were executed, does **NOT** mean [verification](glossary.md#verification).**
    * i.e., a [test case](16-structural-testing.md#test-cases) can have **zero or *weak* assertations**.
* **Edge cases or input combinations can be missed.**
    * i.e., untested boundaries, `null` inputs.
* **Test suites can have **wrong** or **missing** *[requirements](glossary.md#r xequirements)*.**


## How to Get High Test Coverage
<a name="coverage-type"></a>

Going about and writing random [test cases](15-testing.md#test-cases) is **never** a good idea for high test coverage. Random tests will typically result in redundant, equivalent test cases––this is not what we want!  

The question, then, is, "**How can we *effectively* and *efficiently* design test cases that *will* result in high coverage?**"


## Test Criteria
In this section, we will go over **coverage criteria**––i.e., coverage principles and rules. Each **sequential** coverage principle applies or extends its previous principles. 

In testing, always pick criteria(s) based on your program's risk level and its complexity. 

### 1. Line Coverage / Statement Coverage (roughly equivalent): 
<a name="statement"></a>

* The amount of production code lines that are covered by your tests.
    - `line coverage = (covered-lines / total-lines) * 100`
* **Number of code lines is program-dependent!** A program with multiple [statements](glossary.md#statement) and conditions can live on a single line of code.
* **Keep in mind:** Line testing is **only** useful as a **sanity check** to spot complete uncovered code.
    
**Statement Coverage:** The amount of [statements](glossary.md#statement) (logical **instruction/command**) covered by your tests.

### 2. Basic Block Coverage:
<a name="basic"></a>

* **basic block coverage** the amount  of [basic blocks](control-flow.md#basic-block) covered by your tests.
* **To do basic block coverage, make a [control-flow graph](control-flow.md#graph).

### 3. Branch/Decision Coverage:
<a name="branch"></a>

* Branch/decision coverage is the amount of executed [branch](glossary.md#branches) outcomes covered by your tests.

**How many total branches can exist in a program?**
* Let `N` = amount of independent `if` statement/decision in a program.
    - **Each** `N` only needs **2 test cases** to achieve 100% [branch](glossary.md#branch) coverage. 
        - 1. One where the decision evaluates to `True`.
        - 2. One were the decision evaluates to `False`.
    - Because there are `2` decisions for each `N`, the number of total [branches](glossary.md#branch) = (2 + 2 + ... + 2) for `N` terms. **This equals to `2N` total branches.**

### 4. Condition (Basic and Condition+Branch) Coverage:
<a name="condition"></a>

* **Basic condition coverage** is the amount of **atomic boolean sub-conditions** tested. You must evaluate each atomic sub-condition tested to `true` and `false` across your tests.
    *  An **atomic** boolean is a boolean expression containing **no logical *operators*** (`&&`, `||` `!`), and cannot be broken down further.
        * e.g., `isLoggedIn`, `i < 20`, `passwordInput == userPassword`
        * **NOT** atomic booleans: `!isLoggedIn`, `i < 20 || i > 80`, `passwordInput == userPassword && emailInput == userEmail`
    *  A **sub-condition** is a smaller individual requirement that makes up a larger, more complex condition.
        * e.g., condition `age >= 18 && hasTicket` has **sub-conditions** `age >= 18` and `hasTicket` (both atomic booleans too!)
    
    * e.g., consider the **branch** `a == 10 || b == 20`. In basic condition coverage, you test both **atomic boolean sub-conditions** `a == 10` and `b == 20` separately––testing when `a == 10` is `true` and when `a == 10` is `false`. This also applies to `b`.

    **How is this different from branch coverage?**
    * **branch** coverage is only concerned with testing the **overall decision outcome** of a conditional.
        * Consider the branch `a == 10 || b == 20` again. To get the case `true` **in branch coverage**, we can do a test case where `a = 10, b = 1;`. And to get the case `false`, we can try, `a = 8, b = 1;`. **We reached 100% branch coverage!**

* **Condition + Branch Coverage** is the amount of *both* **basic condition** and **branches** covered by tests.

### 5. Path Coverage:
<a name="path"></a>

The amount of specific **combinations** of independent statements/branches/decisions covered by the tests.

* Let `N` = number of independent decisions 
- Each `N` decision splits into 2 *possible* paths, there is `2 x 2 x ... x 2` possibilities of *execution* path **sequences** for `N` independant decisions. This equals to <code>2<sup>N</sup></code> possible paths.

### 6. Modified Condition/Decision Coverage (MC/DC):
<a name="mcdc"></a>

Looks at all **important** combinations of conditions.
- Look at **each** condition in a decision––**independent from its other conditions**. Find **inputs** (states) for that one condition, where if you were to change that one condition alone, **it will affect the entire** decision outcome.
- i.e., **each `boolean` condition in a decision, should independently change the overall decision outcome.**

Instead of having <code>N<sup>2</sup></code> tests to choose from,
***NUMBER OF TESTS REDUCES DOWN TO BE: `N + 1`*** (N + 1 < N<sup>2</sup>)

# Loop Boundary Adequacy
Loop boundary adequacy is a white-box structural testing criterion (one criteria) requiring that **every loop** in a program be **executed zero times, once, and more than once** across a test suite

## Criteria Subsumption
* **Subsumption:** Act of including or absorbing something under a broader category, rule, or group.


# Testing Pyramid
![Diagram of the Testing Pyramid](image-2.png)

## Never Have The Ice-Cream Cone
![Diagram of an Upside-Down Testing Pyramid](image-3.png)


# WIP - Slides 80 to 95.