# Exception Handling
When dealing with errors that happen at **run-time**, appropriate and specific information should be passed to a recipient who will know how to **handle** each error.

### **This is exactly what Exception Handling is meant for!**

## What are Exceptional Conditions/Events?
In programming, an exceptional condition is an **unexpected or abnormal event** that happens during **run-time**, disrupting the program's normal flow of instructions. 

In other words, exceptional conditions are problems that prevent the continuation of the current method or scope. 
`
* Note: **Errors** refer to critical problems only, such as running out of memory or infinite recursion. Exceptional conditions *can* result in a program error, **but not always.**

## Exceptions as Throwable `Objects`
In certain languages such as Java, exceptional condition handling can be done through instances of `Throwable` `Exception object`s, which contain details about what went wrong. 

Example 1:
```java
static void checkAge(int age) {
    if (age < 18) {
        throw new ArithmeticException("Access Denied - Too young!")
    } else {
        System.out.println("Access Granted!")
    }
}
```
In this case, an `ArithmeticException` object is thrown if `age` is less than 18.

Additionally, the program will display, "Access Denied - Too young!" inside the program's terminal. Assuming it is the only method called in the program, the program also crashes. 

## How is Exception Handling Done?
In a Java program, exception handling is primarily done using `try-catch-finally` blocks alongside the `throw` keyword.
1. `try {` Statement
    - Run this code while testing for errors.
2. `} catch {`
    - Run this code iff an error occurs in the try block.
    - `throw` an Exception here!
3. `} finally {`
    - Run this code after try...catch, regardless of result.

### What Exactly Happens When an Exception Object is Thrown?
1. The **thrown** exception (the object instantiated) immediately stops the program's normal code workflow. 

2. The program then looks for the exception's matching error-handling code (usually a `try-catch` statement) by searching backward through the **call stack**.

3. The exception **bubbles** up the call stack, unwinding (i.e., popping) each exited stack frame until something **catches** the exception.

4. If the exception bubbles to the top of the call stack, the runtime environment will catch it.

5. When the runtime environment catches the exception, the `stack trace` stored inside the Exception object is printed, and the current `thread` is terminated––usually crashing the program.

Because Example 1 has no `try-catch` statement in its implementation, the exception will bubble to the top of the call stack, where the runtime environment finally catches the exception.


**TIP: when exception handling, Never add a broad catch "any exception" case: `} catch (`Exception e`){}`.**

## RuntimeException
`RuntimeException`s are automatically thrown by Java, and almost **always** indicate logical programming mistakes that could have been **prevented in the code**. This includes bad data validation, invalid logic, or improper API usage. 

Like any other `Exception`, throwing and not catching a `RuntimeException` causes the program to crash.

**This is why it is bad practice to catch broad exceptions!** Genuine bugs in the code will get masked by a `catch {Exception e}`, leaving bugs to continue existing the program.

## When to use `finally`
If external resources were opened (files, network sockets, databases), **always** release/close them! Other cases include releasing a `Lock` so other threads do not get stuck if an error happens.

## Java's Built-In Exceptions
![A Diagram of Java's Exception Class and its inherited Throwable Objects](image.png)

## `Exception` Class and Making New Exceptions
Java and other Object Oriented Programming languages have an `Exception` class that is the base blueprint for instantiating `Throwable` objects.

To create a custom `Exception` object, simply create a new class that `extends Exception`.

### Inherited Methods (from Throwables)
- `String getMessage()`
- `String getLocalizedMessage()`
- `String toString()`
- `void printStackTrace()`
- `void printStackTrace(PrintStream)`
- `void printStackTrace(java.io.PrintWriter)`
- `StackTraceElement[] getStackTrace()`

Example 2:
```java
class simpleException extends Exception {}

public class InheritingExceptions {

    public void f() throws SimpleException
    {
        System.out.println("Throw SimpleException from f()");
        throw new SimpleException;
    }

    public static void main(String[] args) {
        InheritingExceptions sed = new InheritingExceptions();

        try {
            sed.f(); // prints `"Throw SimpleException from f()"` and throws an `Exception`
        } catch (SimpleException e) {
            System.out.println("Caught it!");
        }

    }

}
```

Code Output:
```bash
Throw SimpleException from f()
Caught it!
```



