# DSA Revision Notes

## Index
* **Basics:** [Big O](#1-big-o-notation) | [Code & Space](#code-analysis-and-space) | [ADTs](#2-abstract-data-types)
* **Linear:** [Linked Lists](#3-linked-lists) | [Head & Tail](#head-and-tail-rules) | [LL Big O Table](#linked-list-time-complexities)
* **Restricted Linear:** [Stacks](#4-stacks) | [Queues & Deques](#5-queues-and-deques) | [ADT to LL Cheat Sheet](#best-linked-list-setup-per-adt)
* **Trees & Heaps:** [Trees](#6-trees) | [Binary Trees](#binary-trees) | [BST vs AVL](#bst-vs-avl) | [Heaps & PQs](#7-priority-queues-and-heaps)
* **Hashing & Sorting:** [Maps & Hash Tables](#8-maps-and-hash-tables) | [Searching & Sorting](#9-searching-and-sorting)
* **Practice:** [Question 2](#question-2) | [Question 4](#question-4)

---

## 1. Big O Notation
* **Big O:** Classifies algorithms by how **run time** grows as input size $n$ grows.
* **Fastest to Slowest:**
  $$O(1) < O(\log n) < O(\sqrt{n}) < O(n) < O(n \log n) < O(n^2) < O(n^3) < O(2^n)$$
* **Finding Big O from $T(n)$:**
  1. Keep only the **fastest-growing** term.
  2. Drop all smaller terms.
  3. Drop constant multipliers (e.g., $4n^3 \rightarrow O(n^3)$).
  4. Constant only (no $n$, like `500000`) $\rightarrow O(1)$.

### Code Analysis and Space
* **Counting $T(n)$ in code:**
  * Count primitive ops: assignments, comparisons, math (`+`, `-`), array lookups (`arr[i]`).
  * Outside a loop $\rightarrow$ runs **once**.
  * Loop `0` to `n - 1`: body runs **$n$ times**; condition check runs **$n + 1$ times**.
* **Additional (Auxiliary) Space:**
  * Counts **new** memory created inside the function (ignore the input passed in).
  * Fixed variables only (e.g., `int i`) $\rightarrow O(1)$.
  * New array/list of size $n$ $\rightarrow O(n)$.

[↑ Top](#index)

---

## 2. Abstract Data Types
* **ADT:** Mathematical blueprint of a data structure.
  * Defines **data types**, **operations**, and **parameters**.
  * Hides **how** it is implemented in code.
* **ADT vs. Data Structure:**
  * **ADT** = the rules (e.g., [Stack](#4-stacks) is LIFO).
  * **Data Structure** = the build (e.g., **Array** or **[Linked List](#3-linked-lists)**).

[↑ Top](#index)

---

## 3. Linked Lists
* Stores objects in linear order using **nodes + pointers** (not contiguous like arrays).
* Used to build: [Stacks](#4-stacks), [Queues](#5-queues-and-deques), [Deques](#5-queues-and-deques), and [Hash Tables](#8-maps-and-hash-tables).
* **Singly Linked (1-way):** `head -> [ 1 | next ] -> [ 2 | next ] -> null`
* **Doubly Linked (2-way):** `null <- [ prev | 1 | next ] <-> [ prev | 2 | next ] -> null`

### Head and Tail Rules
* **`head`:** Points to the **first** node $\rightarrow O(1)$ front access.
* **`tail`:** Points to the **last** node $\rightarrow O(1)$ back access.
* **The Golden Rule (Why End-Deletion Is Tricky):**
  * **Insert at end:** Only needs the **last** node (`tail.next = newNode`).
  * **Delete any node:** Must reach the node **right before it** to rewire `next`.
  * **Singly + `tail`:** Cannot step backward $\rightarrow$ deleting tail still walks from `head` ($O(n)$).
  * **Doubly + `tail`:** Uses `tail.prev` to jump to second-to-last node ($O(1)$).

### Linked List Time Complexities

| Method | Singly (No `tail`) | Singly (`tail`) | Doubly (`head` & `tail`) | Reason |
| :--- | :---: | :---: | :---: | :--- |
| **`addFirst`** | $O(1)$ | $O(1)$ | $O(1)$ | Uses `head` directly |
| **`removeFirst`** | $O(1)$ | $O(1)$ | $O(1)$ | `head = head.next` |
| **`peekFirst`** | $O(1)$ | $O(1)$ | $O(1)$ | Reads `head.data` |
| **`addLast`** | $O(n)$ | **$O(1)$** | **$O(1)$** | `tail` skips traversal |
| **`removeLast`** | $O(n)$ | **$O(n)$** | **$O(1)$** | Needs `prev` pointer |
| **`peekLast`** | $O(n)$ | **$O(1)$** | **$O(1)$** | Reads `tail.data` |
| **`insertAfter(node)`** | $O(1)$ | $O(1)$ | $O(1)$ | Pointer already given |
| **`deleteNode(node)`** | $O(n)$ | $O(n)$ | **$O(1)$** | Singly needs prior node |
| **`insertAt` / `deleteAt`** | $O(n)$ | $O(n)$ | $O(n)$ | Must walk to index |
| **`search` / `contains`** | $O(n)$ | $O(n)$ | $O(n)$ | Scans from `head` |
| **`size` / `isEmpty`** | $O(1)$ | $O(1)$ | $O(1)$ | Tracks a `size` counter |

*(Doubly without `tail` has the same $O(n)$ end operations as Singly without `tail`.)*

[↑ Top](#index)

---

## 4. Stacks
* **Rule:** **LIFO** (Last-In, First-Out) — newest item removed first.
* **Uses:** Function call stack, undo/redo.
* **Errors:** Overflow (push when full) & underflow (pop when empty) throw exceptions.
* **Stack [ADT](#2-abstract-data-types):**
  * `void push(T x)` — add `x` to top
  * `T pop()` — remove & return top
  * `T peek()` — copy top without removing
  * `bool is_empty()` — `true` if empty

[↑ Top](#index)

---

## 5. Queues and Deques

### Queues
* **Rule:** **FIFO** (First-In, First-Out) — oldest item removed first *(like a line)*.
* **Errors:** Throws error if adding to full or removing from empty.
* **Queue [ADT](#2-abstract-data-types):** `enqueue(x)` (back), `dequeue()` (front), `peek()`, `is_empty()`.

### Deques
* **Rule:** Double-ended queue — add & remove at **either** end.
* **Deque [ADT](#2-abstract-data-types):** `addFirst`, `addLast`, `removeFirst`, `removeLast`, `peekFirst`, `peekLast`, `is_empty`.

### Restrictions (Stacks & Queues)
* You **cannot:**
  1. Access middle items
  2. Rearrange items arbitrarily
  3. Efficiently search or sort
* Implemented with **arrays** or **[Linked Lists](#3-linked-lists)**.
* *Reminder: Check slide 43, lecture 10/11.*

### Best Linked List Setup per ADT
Match the ends used to the [LL Big O Table](#linked-list-time-complexities) for all **$O(1)$** ops:

| ADT | Ends Used | Best Linked List Setup | Mapping |
| :--- | :--- | :--- | :--- |
| **Stack** | One end only | Singly (no `tail`) at **`head`** | `push` = `addFirst`, `pop` = `removeFirst` |
| **Queue** | Back in, front out | Singly (`head` + `tail`) | `enqueue` = `addLast`, `dequeue` = `removeFirst` |
| **Deque** | Both ends | Doubly (`head` + `tail`) | Needs $O(1)$ `removeLast` |

[↑ Top](#index)

---

## 6. Trees
* **Definition:** Nodes in a parent-child hierarchy:
  * Exactly **1 root** (no parent).
  * Every other node has **1 unique parent**.
* **Key Terms:**
  * **Leaf (External):** 0 children.
  * **Internal:** 1+ children.
  * **Ancestor:** $a$ is an ancestor of $b$ if $a = b$ or $a$ is an ancestor of $b$'s parent.
  * **Path:** Sequence of nodes connected by edges.
  * **Depth of $p$:** # of ancestors of $p$ (excluding $p$). Root = $0$. Max depth = $O(n)$.
  * **Height of $p$:** $0$ if leaf; else $1 + \max(\text{child heights})$.

### Binary Trees
* Ordered tree: **at most 2 children** per node (`left`, `right`; `left` comes first).
* **Proper Binary Tree:** Every node has **0 or 2** children.
* **Height ($n$ nodes):** Min = $\lfloor \log_2 n \rfloor$; Max (worst case) = $n - 1$.

### BST vs AVL
* **BST** (left $<$ node $<$ right):
  * Search / Insert / Delete: **$O(\log n)$** average, **$O(n)$** worst case (skewed).
* **AVL** (self-balancing BST):
  * Search / Insert / Delete: Always **$O(\log n)$**.

[↑ Top](#index)

---

## 7. Priority Queues and Heaps

### Keys
* Data used to identify or order items (`a.key == b.key` means equal).

### Priority Queue
* Removes the **smallest [key](#keys)** (not the oldest item).
* **[ADT](#2-abstract-data-types):** `insert(item)`, `removeMin()`, `min()`, `size()`, `empty()`.

### Min-Heap
* A **complete [Binary Tree](#binary-trees)** implementing a [Priority Queue](#priority-queue).
* **Heap-Order Property:** `v.key >= parent(v).key` (smallest key is always at root).
* **Height:** Always $\lfloor \log_2 n \rfloor$.
* **Time Complexities:**
  * `min()` $\rightarrow O(1)$
  * `insert()` / `removeMin()` $\rightarrow O(\log n)$ worst, $O(1)$ best
  * Heapsort $\rightarrow O(n \log n)$

### Heap Height Proof
* **Perfect Binary Tree:** $n = 2^{h+1} - 1$
* **Complete Binary Tree:** $2^h \le n \le 2^{h+1} - 1 < 2^{h+1}$
* Take $\log_2$ of all sides:
  $$h \le \log_2 n < h + 1 \implies h = \lfloor \log_2 n \rfloor$$

[↑ Top](#index)

---

## 8. Maps and Hash Tables
* **Map [ADT](#2-abstract-data-types):** Mini "database" storing `([key](#keys), value)` pairs.
* **Hash Table:** Implements a Map (uses [Linked Lists](#3-linked-lists) for collision chaining).
  * **Search / Insert / Delete:** $O(1)$ average, $O(n)$ worst case.
* **String Hash Function:**
  $$x_0 a^{k-1} + x_1 a^{k-2} + \dots + x_{k-2} a + x_{k-1}$$
* **Horner's Rule** *(avoids large powers)*:
  $$x_{k-1} + a(x_{k-2} + a(x_{k-3} + \dots + a(x_2 + a(x_1 + a x_0))))$$

[↑ Top](#index)

---

## 9. Searching and Sorting
* **Binary Search:** $O(\log n)$ — **must** be sorted.
* **Sorted:** Least $\rightarrow$ greatest | **Reverse sorted:** Greatest $\rightarrow$ least.

| Algorithm | Average | Worst | Quick Note |
| :--- | :---: | :---: | :--- |
| **Insertion Sort** | $O(n^2)$ | $O(n^2)$ | $O(n)$ if already sorted |
| **Selection Sort** | $O(n^2)$ | $O(n^2)$ | Finds min each pass |
| **Bubble Sort** | $O(n^2)$ | $O(n^2)$ | Swaps adjacent pairs |
| **Heap Sort** | $O(n \log n)$ | $O(n \log n)$ | Uses a [Min-Heap](#min-heap) |
| **Merge Sort** | $O(n \log n)$ | $O(n \log n)$ | $O(n)$ extra space |
| **Quick Sort** | $O(n \log n)$ | **$O(n^2)$** | Bad pivot = worst case |
| **Bucket Sort** | $O(n + N)$ | $O(n + N)$ | $N =$ # of buckets |
| **Radix Sort** | $O(d(n+k))$ | $O(d(n+k))$ | $d =$ # of digits *(notes: $O(d)$)* |

[↑ Top](#index)

---

## 10. Exam Walkthroughs

### Question 2
> **The Trick:** Insert & delete **at the end only** = a **[Stack](#4-stacks)** built on the **back** of a [Linked List](#3-linked-lists). Just read `addLast` and `removeLast` from the [LL Big O Table](#linked-list-time-complexities).

* **i. Insert at end (Singly, no `tail`):** **$O(n)$**
  * Must walk from `head` through all $n$ nodes to reach the end.
* **ii. Delete at end (Singly, no `tail`):** **$O(n)$**
  * Must walk from `head` to the **second-to-last** node to set its `next = null`.
* **iii. Add `tail` pointer (Singly):**
  * **Insert $\rightarrow O(1)$:** Attaches directly at `tail` (no walk).
  * **Delete $\rightarrow$ stays $O(n)$:** No `prev` pointer; still walks from `head` to reach second-to-last node.
* **iv. Switch to Doubly Linked List (with `tail`):**
  * **Delete $\rightarrow O(1)$** (Insert stays $O(1)$).
  * Jumps directly to second-to-last node using `tail.prev`.
* *(Tip: Putting both ops at **`head`** instead gives $O(1)$ with just a basic Singly Linked List!)*

---

### Question 4

#### Part i — Big O from $T(n)$ ($n \ge 2$)
* **a)** $5\sqrt{n} + 3\log_2 n \rightarrow$ **$O(\sqrt{n})$** *(square root beats log)*
* **b)** $4n^3 + 7n^2 + 2n + 1 \rightarrow$ **$O(n^3)$** *(highest power wins)*
* **c)** $500000 \rightarrow$ **$O(1)$** *(constant)*
* **d)** $2^n + n^5 + 100 \rightarrow$ **$O(2^n)$** *(exponential beats polynomial)*