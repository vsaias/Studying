# Predefined Code
Existing code that is written and tested that is ready to use.

**Examples**: built-in libraries, frameworks, templates, or boilerplate code.

# Regression
A type of bug where a previously working feature or behaviour stops properly working after a change is made.

# Unit
A unit is a small contained piece of code within the software.

Examples: functions, classes, class methods, or modules.

# Component
A unit that exists in the software structure. 

# Behaviour
**What** a unit, component or class does at run-time. 

# Statement
A statement is a complete, **standalone instruction** that tells the computer to perform a specific action.

# Module
A module is a reusable, self-contained unit of code (file, class, or set of functions) that provides specific [functionality](glossary.md#functionality). 

# Framework
A [pre-defined](#predefined-code) skeleton structure of multiple [modules](#module) or libraries that dictate how an overall application can be organized and executed. 

# System
A large structure of interacting units, components, or modules working toward a shared goal. Systems can be formed from systems.

Example: a class, package, or software.

# Functionality
In software, a functionality *usually* describes what a system or a system component actually does at a **user-level**.

# Function
In software, a function is a reusable **unit** of code that is **designed** to *perform* a specific task.

Usually, a code-level [functionality](glossary.md#functionality) is only referred to as a "function" if the function exists as standalone code (i.e., not part of an object or class). 

# Method
A method is a code-level [functionality](glossary.md#function) contained in an object or `Class`. 

# Requirements
**The specified desired outcomes.** 

**What** a system or product **must do** to solve a problem. 

# Specification
**The technical solutions.**

**How** a system or product **must be designed or built** to solve a problem. 

# Validation
Ensuring the system or product **solves a problem and is useful**.

**Ask,** "Is this solving a problem? If it does, is it is this what users want?"

# Verification
Ensuring the system or product **matches given requirements, rules, and specifications**.

**Ask,** "Is this built right? Does it meet the requirements, rules and specifications?"

# Software Architecture
As a noun, 'software architecture' is the **fundamental organization** of software components.

It is also the **practice** of designing, organizing, and building **high-level** software structures. High level structures are the grouped, **major components** of a software that form a blueprint solution to the software.

# Dependencies
Code dependencies are code, libraries, modules, framework, or external services that a program **relies** on to build or run properly. 

Dependencies can be **internal** or **external**, based on who *owns* or *maintains* the dependency relative to the software.

**Internal Dependencies:** Code or data written and maintained within the selected specific software or owned by the software organization.

**External Dependencies:** Code, services, or data outside a software that is maintained by a third party.

# Edge Cases
In programming, **edge cases** are rare, extreme, or boundary conditions where a program's normal assumptions can break. Edge cases sit at the outer limits of inputs, data structures, or operating states rather than the everyday, `happy path`.

## Examples
* **Empty or null inputs**
    `arr[]`, `String ""`, `0` or `null` when a function expects positive numbers.

* **Boundary Array indexes**
    Accessing invalid indexes such as `-1`, or off-by-one logic;
    - `arr` of length `15`, but software checks from `i = 0; i <= arr.length()` to print `arr[i]`. 
        - **Error:** `arr`'s values are only contained from index 0 up to 14, but will try to print `arr[15]`.
        - **Fix:** Instead of `i <= arr.length`, it should be `i < arr.length()`.


# Branch
A single step or outcome at a decision point.

# Path
A path is a valid sequence of connected [branches](#branch) from one [point](control-flow.md) to another.

# Execution Path
A full sequence of connected [branches](#branch) from [entry to exit](control-flow.md).

# Basic Block
A **basic block** is a linear chunk of the source code that starts at one [entry point](control-flow.md#points), running to an exit point without internal branches (**i.e., statements that are executed together**). 