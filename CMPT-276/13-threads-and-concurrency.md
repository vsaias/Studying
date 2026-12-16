# Lecture 13: Threading and Concurrency

## Definitions
### Threads
Simply, a thread is the smallest sequence of instructions (code/work) that your operating system schedules to run on your CPU. All applications have **at least** one thread. 

### Concurrency
**Concurrency** is about **managing** multiple tasks over overlapping time periods. A code, task, or application is said to be **concurrent** if it exhibits or supports concurrency.

### Parallelism
**Parallelism** is about **executing** multiple tasks at the *exact* same instance. 

## Concurrency vs. Parallelism
Concurrency is about structuring and coordinating tasks, while parallelism is concerned with program execution and speed. 

**They both work together to create an efficient program, but be advised that they are not the same thing!*

## Analogical Way to Think of Threads and Concurrency
Think of threads as workers who handle different tasks at the same time. These workers do their tasks in the same small workplace, which makes communication fast and happens with little effort. Likewise, they can also easily and quickly share information among one another.

### **Example: An Amazon Warehouse**
One worker is responsible for packaging items, another has to load packages into a van, and someone else is responsible for delivery. As the loader is carrying Package #1 into the van, the packager might already be taping up Package #2. 

**In Translation:**
1. Amazon: **Program** or Application
2. Warehouse: **Process**
3. Packager, Loader, and Driver: **Threads**
4. Packaging **while** Loading: **Concurrency** -> Packager does **not** wait for the Loader to finish, but instead the packager can keep on packaging and loader can keep loading.

## Other Thread/Concurrency Must-Knows
* All active threads execute **concurrently** and run separately
* Memory is shared and accessed simultaneously by threads/CPUs/cores

## Defining and Starting a Thread [2 Options]

### Option 1: Implement `Runnable`
- **Declares** an abstract `run()` method that must get defined
- the `Runnable` object is then passed to a `Thread` constructor

### Option 2: Extend `Thread`
- **Implements** `run()`, which can be overridden
- is a `Thread` object

## Thread Methods
* `Thread.sleep(int ms)`
    * causes current thread to suspend execution for `ms` milliseconds
    * static method

* `t.join()`
    * causes the current thread to pause until `t`'s thread terminates.
    * instance method

## Synchronization Operations for Concurrency Control
Concurrency depends on the **order** in which threads are **scheduled**.

Some schedules produce undesirable results, but **synchronization** (locks) can be used to prevent undesired thread schedules.

## Mutual Exclusion and Locks
Every Java **object** has an associated lock, called a monitor or **intrinsic** lock.

Only one thread can own a given monitor lock at a time, and any other threads trying to acquire it block and wait. Additionally, any 'Object' can be used as a lock.

You can use `synchronized` on methods to acquire a lock automatically on entry and release it automatically on exit.

## Race Conditions

## Liveness
Liveness is a concurrent application's ability to execute in a timely
manner. 

### 1. Deadlock

### 2. Starvation

### 3. Livelock