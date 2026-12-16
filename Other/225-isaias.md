# Data Structures & Algorithms Revision Notes

## Quick Navigation Index
* **Concepts & Notation:** [Big(O)](#1-ranking-algorithms--big-o-notation) | [Abstract Data Types (ADT)](#3-abstract-data-types-adt) | [Keys](#keys)
* **Linear Structures:** [Linked Lists](#linked-lists) | [Stacks](#stacks) | [Queues](#queues) | [Deques](#deques)
* **Non-Linear & Associative Structures:** [Trees](#4-trees) | [Binary Trees](#binary-trees) | [Priority Queues](#priority-queues) | [Heaps](#heaps) | [Maps & Hash Tables](#6-maps--hash-tables)
* **Algorithms:** [Binary Search](#1-ranking-algorithms--big-o-notation) | [Sorting](#7-sorting)

---

## 1. Ranking Algorithms & Big O Notation
* **Big(O):** Mathematical notation used to classify algorithms according to **run time** (see [Sorting](#7-sorting) and [Linear Structures](#2-linear-data-structures)).
* Know run time of **sorting & search** algorithms:
  * **Binary Search:** $O(\log n)$, but must be a sorted list
  * **Selection Sort:** $O(n^2)$ *(see [Sorting](#7-sorting))*
  * **$O(n \log n)$:** *(e.g., [Merge Sort](#7-sorting), [Heap Sort](#heaps))*
* Time complexity of **[Linked Lists](#linked-lists)** (singly & doubly)
  * **[Trees](#4-trees)** (BST, AVL)

[↑ Back to Top](#quick-navigation-index)

---

## 2. Linear Data Structures

### Linked Lists
* Storing objects in linear order:
  * Similar to arrays, but order is determined by **pointers**.
  * Used to implement **[Stacks](#stacks), [Hash Tables](#6-maps--hash-tables), and [Queues](#queues)**.
* **Singly Linked List:** `Head -> [ 1 | next ] -> [ 2 | next ] -> [ 3 | null ]`
* **Doubly Linked List:** `null <- [ prev | 1 | next ] <-> [ prev | 2 | next ] <-> [ prev | 3 | next ] -> null` *(with `Head` and `tail` pointers)*
* **Time Complexity** *(see [Big(O)](#1-ranking-algorithms--big-o-notation))*:
  * **Insert:** $O(1)$
  * **Delete:** $O(n)$

### Stacks
* Like [Linked Lists](#linked-lists), they are **dynamic** *(defined formally by the [Stack ADT](#stack-adt))*.
* **Good for:** Tracking function calls, undo/redo.
* **Operations:** Insert (`push`) & delete (`pop`).
  * **Last-In, First-Out (LIFO):** In other words, the newest item is removed first.
* **Stack overflow & underflow:** Throw exceptions.

### Queues
* Like [Stacks](#stacks), but remove the oldest item first *(like a line)*.
* Throw errors for adding to full or removing from empty.
* Includes `is_empty()` and `peek()`.

### Deques
* Add and remove at either end *(combines [Stack](#stacks) and [Queue](#queues) behavior)*.

### Key Notes on Stacks & Queues
* With [Stacks](#stacks) & [Queues](#queues), you **can't**:
  1. Access middle items
  2. Rearrange items arbitrarily
  3. Efficiently search/sort items *(see [Sorting](#7-sorting))![[225-isaias.pdf]]*
* Implement stacks & queues with **arrays or [Linked Lists](#linked-lists)**.
* *Reminder: Also check out slide 43, lecture 10/11.*

[↑ Back to Top](#quick-navigation-index)

---

## 3. Abstract Data Types (ADT)
* **Abstract Data Types:** Mathematical model of a data structure *(see also [Priority Queue ADT](#priority-queues) and [Map ADT](#6-maps--hash-tables))*.
  * Specifies stored data's **types, operations, and parameters**.

### Stack ADT
*(Implementation details under [Stacks](#stacks))*
* `void push(T x)` — put `x` at top
* `T pop()` — remove top element
* `T peek()` — return a copy of top element
* `bool is_empty()` — returns true if stack is empty

[↑ Back to Top](#quick-navigation-index)

---

## 4. Trees
* **Tree:** A tree $T$ is a set of nodes in a parent-child relationship with the following properties:
  1. If $T$ is nonempty, it has a **root** node that has **no parent**.
  2. Each node $v$ of $T$, other than the root, has a unique **parent** node $w$; $v$ is a **child** of $w$.
* *In a tree, there is **one** root, & non-root nodes must have **one** parent.*
* **External / Leaf Nodes:** Nodes with no children.
* **Internal Nodes:** Nodes with 1 or more children.
* **Ancestor:** Node $a$ is an ancestor of $b$ if $a = b$, or $a$ is an ancestor of the parent of $b$.
* **Path:** Sequence of nodes such that any 2 adjacent nodes on the path connect by an edge.
* **Depth:** Depth of a node $p$ is the number of ancestors of $p$, excluding $p$ itself.
  * Maximum depth of a tree with $n$ nodes is $O(n)$.
* **Height:**
  * If $p$ is a leaf, height of $p$ is $0$.
  * Else, height is $1 + \max(\text{height of a child of } p)$.

### Binary Trees
* **Binary Tree:** Ordered [Tree](#4-trees) where each node has at most 2 children *(used to build [Heaps](#heaps))*.
  * Children are labelled **left** or **right**.
  * **Left** comes before **right** child.
* **Proper Binary Trees:** Every node has 0 or 2 children.
* **Binary Tree Facts:**
  1. A tree with $n$ nodes has min height $\log n$ & max height $n$ *(worst case)*.

[↑ Back to Top](#quick-navigation-index)

---

## 5. Priority Queues & Heaps

### Keys
* **Keys:** Data item used to identify/order items *(used in [Priority Queues](#priority-queues), [Heaps](#heaps), and [Maps](#6-maps--hash-tables))*.
  * Items $a$ & $b$ are equal if `a.key == b.key`.

### Priority Queues
* **Priority Queue:** Like a regular [Queue](#queues), but only removes the smallest [Key](#keys) *(instead of oldest)*.
  * **[ADT](#3-abstract-data-types-adt):**
    * `void insert(T item)`
    * `void removeMin()`
    * `T min()`
    * `int size()`
    * `bool empty()`

### Heaps
* A heap is a **complete [Binary Tree](#binary-trees)** and satisfies the **heap order property**:
  * For