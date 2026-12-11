


# Lecture 13: Threads and Concurrency

## What are Threads
Simply, a thread is the smallest sequence of instructions (code/work) that your operating system schedules to run on your CPU. All applications have **at least** one thread. 


## What is Concurrency?
In programming, **concurrency** is about **managing** multiple tasks over overlapping time periods. 

## What is Parallelism?
In contrast, **parallelism** is about **executing** multiple tasks at the exact same instance. 

### Differences
Concurrency is about structuring and coordinating tasks, while parallelism is concerned with program execution and speed. 

*They both work together to create an efficient program, but be advised that they are not the same thing!*

### Analogical Way to Think of Threads and Concurrency
Think of threads as workers who handle different tasks at the same time. These workers do their tasks in the same small workplace, which makes communication fast and happens with little effort. Likewise, they can also easily and quickly share information among one another.

**Amazon and one of their warehouses**
One worker is responsible for packaging items, another has to load packages into a van, and someone else is responsible for delivery. As the loader is carrying Package #1 into the van, the packager might already be taping up Package #2. 

**Translating this**:
1. Amazon: Program or application
2. Warehouse: Process
3. Packager, Loader, and Driver: Threads
4. Packaging **while** Loading: **Concurrency**. Packager does **not** wait for the Loader to finish, but instead the packager can keep on packaging and loader can keep loading

## Other Thread/Concurrency Must-Knows
* All active threads execute **concurrently** and run separately
* Memory is shared and accessed simultanously by threads/CPUs/cores
* You must **Synchronize** operations for concurreny control

## Defining and Starting a Thread [2 Methods]
### Method 1: Implement `Runnable`
    - **Declares** an abstract `run()` method that must get defined
    - the `Runnable` object is then passed to a `Thread` constructor
### Method 2: Extend `Thread`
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
