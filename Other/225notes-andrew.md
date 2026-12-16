# Data Structures & Algorithms Revision Notes

## Quick Navigation Index
* **Foundations:** [Big O & Resource Functions](#1-big-o-notation-and-resource-functions) | [Abstract Data Types (ADT)](#2-abstract-data-types)
* **Linear Structures:** [Linked Lists](#3-linked-lists) ([Head & Tail](#head-and-tail-pointers) | [Method Big O Table](#linked-list-method-time-complexities)) | [Stacks, Queues & Deques](#4-stacks-queues-and-deques)
* **Non-Linear & Associative:** [Trees & BST/AVL](#5-trees) | [Priority Queues & Heaps](#6-priority-queues-and-heaps) | [Maps & Hash Tables](#7-maps-and-hash-tables)
* **Algorithms:** [Searching & Sorting](#8-searching-and-sorting)
* **Exam Practice:** [Question 2 Walkthrough](#question-2-walkthrough) | [Question 4 Walkthrough](#question-4-walkthrough)

---

## 1. Big O Notation and Resource Functions
* **Big O:** Mathematical notation used to classify algorithms according to how their **run time** grows as the input size $n$ gets large.
* **Growth Rates (Fastest to Slowest):**
  $$O(1) < O(\log n) < O(\sqrt{n}) < O(n) < O(n \log n) < O(n^2) < O(n^3) < O(2^n)$$
* **Turning a Resource Function $T(n)$ into Big O:**
  1. Find the **fastest-growing (dominant)** term using the ranking above.
  2. Drop all smaller terms.
  3. Drop any constant multipliers in front of the dominant term.
  4. If there is no $n$ at all (just a constant number like `500000`), it is **$O(1)$**.
* **How to Find $T(n)$ from Code:**
  * Count how many **primitive operations** run (variable assignments, comparisons, math `+`/`-`, array lookups `arr[i]`).
  * Code outside a loop runs **once** (constant).
  * Code inside a loop from `0` to `n - 1` runs **$n$ times** (and the loop condition check runs **$n + 1$ times** because it checks one extra time when it turns `false`).
* **Additional (Auxiliary) Space Complexity:**
  * Measures **extra memory** created *inside* the function—**do not** count the input array/list that was already passed in.
  * Only creating a few fixed variables (like `int i = 0`) $\rightarrow$ **$O(1)$ space**.
  * Creating a brand-new array or list of size $n$ $\rightarrow$ **$O(n)$ space**.

[↑ Back to Top](#quick-navigation-index)

---

## 2. Abstract Data Types
* **Abstract Data Type (ADT):** A mathematical blueprint of a data structure.
  * Specifies **what** data types are stored, **what** operations exist, and their **parameters**.
  * Does **not** specify **how** it is coded under the hood.
* **ADT vs. Data Structure:**
  * An **ADT** is the *rulebook* (e.g., a [Stack](#stacks) must be Last-In, First-Out).
  * A **Data Structure** is the *actual implementation* (e.g., building that Stack with an **array** or a **[Linked List](#3-linked-lists)**).

[↑ Back to Top](#quick-navigation-index)

---

## 3. Linked Lists
* **Definition:** Stores objects in linear order using **nodes** connected by **pointers** (unlike arrays, which sit side-by-side in memory).
* **Used to implement:** [Stacks](#stacks), [Queues](#queues), [Deques](#deques), and [Hash Tables](#7-maps-and-hash-tables).
* **Visual Structure:**
  * **Singly Linked List (1-way):** `head -> [ 1 | next ] -> [ 2 | next ] -> [ 3 | null ]`
  * **Doubly Linked List (2-way):** `null <- [ prev | 1 | next ] <-> [ prev | 2 | next ] <-> [ prev | 3 | next ] -> null`

### Head and Tail Pointers
* **`head` pointer:** Always points to the **first** node. Gives instant **$O(1)$** access to the front.
* **`tail` pointer:** Always points to the **last** node. Gives instant **$O(1)$** access to the back.
* **The Golden Rule of Linked Lists (Why Deleting at the End Trips People Up):**
  * To **insert** at the end, you only need the **last** node (so you can set `last.next = newNode`).
  * To **delete** a node, you **must** reach the node **right before it** so you can rewire its `next` pointer!
  * **Singly Linked List + `tail`:** You can jump to the last node in $O(1)$ for insertion, **but** you only have forward (`next`) arrows—you cannot step backward to the second-to-last node! To delete the tail, you still have to walk all the way from `head` $\rightarrow$ **$O(n)$**.
  * **Doubly Linked List + `tail`:** Every node has a backward (`prev`) pointer. `tail.prev` takes you straight to the second-to-last node in **$O(1)$**!

### Linked List Method Time Complexities

| Operation / Method | Singly (No `tail`) | Singly (With `tail`) | Doubly (With `head` & `tail`) | Why? |
| :--- | :---: | :---: | :---: | :--- |
| **`addFirst` / `insertFront`** | $O(1)$ | $O(1)$ | $O(1)$ | Directly updates `head`. |
| **`removeFirst` / `deleteFront`** | $O(1)$ | $O(1)$ | $O(1)$ | Directly moves `head = head.next`. |
| **`peekFirst` / `getFirst`** | $O(1)$ | $O(1)$ | $O(1)$ | Reads `head.data` directly. |
| **`addLast` / `insertEnd`** | $O(n)$ | **$O(1)$** | **$O(1)$** | No `tail`: must walk from `head`. With `tail`: sets `tail.next = newNode`. |
| **`removeLast` / `deleteEnd`** | $O(n)$ | **$O(n)$** | **$O(1)$** | Singly lists must walk from `head` to reach the **second-to-last** node. Doubly uses `tail.prev`. |
| **`peekLast` / `getLast`** | $O(n)$ | **$O(1)$** | **$O(1)$** | No `tail`: must walk to end. With `tail`: reads `tail.data`. |
| **`insertAfter(node)`** *(pointer already given)* | $O(1)$ | $O(1)$ | $O(1)$ | Just rewires `next` (and `prev`) pointers at that spot. |
| **`deleteNode(node)`** *(pointer already given)* | $O(n)$ | $O(n)$ | **$O(1)$** | Singly still needs to walk from `head` to find the node *before* it; Doubly uses `node.prev`. |
| **`insertAt(index)` / `deleteAt(index)`** | $O(n)$ | $O(n)$ | $O(n)$ | Must walk node-by-node to reach the middle index (no instant indexing like arrays). |
| **`search(val)` / `contains(val)`** | $O(n)$ | $O(n)$ | $O(n)$ | Worst case checks every node from `head` to end. |
| **`size()` / `isEmpty()`** | $O(1)$ | $O(1)$ | $O(1)$ | Assumes a `size` counter variable is maintained (otherwise `size()` is $O(n)$). |

*(Note: A Doubly Linked List **without** a `tail` pointer has the same $O(n)$ end times as a Singly Linked List without `tail`, because you still have to walk from `head` to reach the end.)*

[↑ Back to Top](#quick-navigation-index)

---

## 4. Stacks, Queues, and Deques
* **What they have in common:**
  * Like [Linked Lists](#3-linked-lists), they can grow dynamically.
  * Implemented under the hood using **arrays** or **[Linked Lists](#3-linked-lists)**.
  * With stacks & queues, you **cannot**:
    1. Access middle items
    2. Rearrange items arbitrarily
    3. Efficiently search or sort items
* *Lecture reminder: Check out slide 43, lecture 10/11.*

### Stacks
* **Rule:** **Last-In, First-Out (LIFO)** — the newest item added is the first one removed *(like a stack of plates)*.
* **Good for:** Tracking function calls (call stack), undo/redo features.
* **Errors:** **Stack overflow** (pushing when full) & **stack underflow** (popping when empty) throw exceptions.
* **Stack [ADT](#2-abstract-data-types):**
  * `void push(T x)` — put `x` at the top
  * `T pop()` — remove & return top element
  * `T peek()` — return a copy of top element without removing
  * `bool is_empty()` — returns `true` if stack is empty

### Queues
* **Rule:** **First-In, First-Out (FIFO)** — the oldest item is removed first *(like waiting in line)*.
* **Errors:** Throws errors for adding to a full queue or removing from an empty queue.
* **Queue [ADT](#2-abstract-data-types):**
  * `void enqueue(T x)` — add `x` to the back
  * `T dequeue()` — remove & return element from the front
  * `T peek()` — look at front element without removing
  * `bool is_empty()` — returns `true` if queue is empty

### Deques
* **Rule:** **Double-Ended Queue** — add and remove from **either** the front or the back.
* **Deque [ADT](#2-abstract-data-types):**
  * `addFirst(x)` / `addLast(x)`
  * `removeFirst()` / `removeLast()`
  * `peekFirst()` / `peekLast()` / `is_empty()`

### Connecting the Dots: Stacks, Queues, and Deques as Linked Lists
If you know which ends a Stack, Queue, or Deque touches, you immediately know which [Linked List](#linked-list-method-time-complexities) setup makes every operation **$O(1)$**:

| ADT | Which Ends Are Used? | Best Linked List Setup for All $O(1)$ | Why? |
| :--- | :--- | :--- | :--- |
| **Stack (LIFO)** | Add & remove at **one end only** | **Singly Linked List** *(no `tail` needed!)* — operate at **`head`** | `push` = `addFirst` $O(1)$, `pop` = `removeFirst` $O(1)$. *(Doing it at the tail instead is what makes [Question 2](#question-2-walkthrough) slow!)* |
| **Queue (FIFO)** | Add at **back**, remove at **front** | **Singly Linked List with `head` & `tail`** | `enqueue` = `addLast` $O(1)$, `dequeue` = `removeFirst` $O(1)$. Never needs `removeLast`! |
| **Deque** | Add & remove at **both ends** | **Doubly Linked List with `head` & `tail`** | Needs `removeLast` in $O(1)$, which requires `prev` pointers. |

[↑ Back to Top](#quick-navigation-index)

---

## 5. Trees
* **Tree:** A set of nodes in a parent-child relationship where:
  1. If nonempty, there is exactly **one root** node with **no parent**.
  2. Every non-root node $v$ has **one unique parent** $w$ ($v$ is a child of $w$).
* **Core Vocabulary:**
  * **External / Leaf Node:** Node with **0 children**.
  * **Internal Node:** Node with **1 or more children**.
  * **Ancestor:** Node $a$ is an ancestor of $b$ if $a = b$, or $a$ is an ancestor of $b$'s parent.
  * **Path:** Sequence of nodes where every 2 adjacent nodes connect by an edge.
  * **Depth of node $p$:** Number of ancestors of $p$ (excluding $p$ itself). Root has depth $0$. Max depth of a tree with $n$ nodes is $O(n)$.
  * **Height of node $p$:**
    * If $p$ is a leaf $\rightarrow$ height is **$0$**.
    * Otherwise $\rightarrow$ $1 + \max(\text{height of } p\text{'s children})$.

### Binary Trees, BST, and AVL
* **Binary Tree:** Ordered tree where every node has **at most 2 children** (`left` and `right`; `left` comes before `right`).
* **Proper Binary Tree:** Every node has **0 or 2** children.
* **Height Facts ($n$ nodes):**
  * **Min height (balanced/complete):** $\lfloor \log_2 n \rfloor \rightarrow O(\log n)$
  * **Max height (worst case / straight line):** $n - 1 \rightarrow O(n)$
* **BST vs. AVL Time Complexities (Search, Insert, Delete):**
  * **Binary Search Tree (BST):** Left subtree $<$ node $<$ right subtree.
    * **Average (balanced):** $O(\log n)$
    * **Worst case (skewed like a linked list):** $O(n)$
  * **AVL Tree (Self-Balancing BST):** Automatically rotates nodes to keep height $O(\log n)$.
    * **Search / Insert / Delete (Average & Worst):** Always **$O(\log n)$**.

[↑ Back to Top](#quick-navigation-index)

---

## 6. Priority Queues and Heaps

### Keys
* **Key:** Data item used to identify or order items (used in [Priority Queues](#priority-queues), [Heaps](#heaps), and [Maps](#7-maps-and-hash-tables)).
* Items $a$ and $b$ are equal if `a.key == b.key`.

### Priority Queues
* Like a regular [Queue](#queues), **except** it always removes the **smallest key** (min-priority) instead of the oldest item.
* **Priority Queue [ADT](#2-abstract-data-types):**
  * `void insert(T item)`
  * `void removeMin()`
  * `T min()`
  * `int size()`
  * `bool empty()`

### Heaps
* A **Min-Heap** implements a [Priority Queue](#priority-queues). It is a **complete [Binary Tree](#binary-trees-bst-and-avl)** that satisfies the **heap-order property**:
  * For every node $v$ (other than root): `v.key >= parent(v).key` *(every node is bigger than or equal to its parent, so the smallest key is always at the root)*.
* **Height:** Always $\lfloor \log_2 n \rfloor$ (longest root-to-leaf path).
* **Time Complexities:**
  * **`min()`:** $O(1)$
  * **`insert()`:** Worst case $O(\log n)$, best case $O(1)$
  * **`removeMin()`:** Worst case $O(\log n)$, best case $O(1)$
  * **Heapsort:** $O(n \log n)$ *(see [Sorting](#8-searching-and-sorting))*

### Heap Height Proof
* A **Perfect Binary Tree** of height $h$ has exactly $n = 2^{h+1} - 1$ nodes.
* A **Complete Binary Tree** of height $h$ has at least $2^h$ nodes and at most $2^{h+1} - 1$ nodes:
  $$2^h \le n \le 2^{h+1} - 1 < 2^{h+1}$$
* Take $\log_2$ of all sides:
  $$h \log_2 2 \le \log_2 n < (h+1) \log_2 2$$
  $$h \le \log_2 n < h + 1$$
  $$\therefore h = \lfloor \log_2 n \rfloor$$

[↑ Back to Top](#quick-navigation-index)

---

## 7. Maps and Hash Tables
* **Map [ADT](#2-abstract-data-types):** Mini "database" that stores `([key](#keys), value)` pairs.
* **Hash Tables:** Data structure used to implement maps (often uses [Linked Lists](#3-linked-lists) at each bucket to handle collisions via chaining).
  * **Time Complexity (Search / Insert / Delete):** **$O(1)$ average**, **$O(n)$ worst case** (if all keys collide into the same bucket).
* **Polynomial String Hash Function:**
  $$x_0 a^{k-1} + x_1 a^{k-2} + \dots + x_{k-2} a + x_{k-1}$$
* **Horner's Rule** *(faster way to evaluate the polynomial without computing large powers)*:
  $$x_{k-1} + a(x_{k-2} + a(x_{k-3} + \dots + a(x_2 + a(x_1 + a x_0))))$$

[↑ Back to Top](#quick-navigation-index)

---

## 8. Searching and Sorting
* **Binary Search:** **$O(\log n)$**, *must* be a **sorted** list (cuts search space in half each step).
* **Sorted order:** Least to greatest vs. **Reverse sorted:** Greatest to least.

| Algorithm | Average Time | Worst-Case Time | Key Notes |
| :--- | :---: | :---: | :--- |
| **Insertion Sort** | $O(n^2)$ | $O(n^2)$ | $O(n)$ best case if already sorted |
| **Selection Sort** | $O(n^2)$ | $O(n^2)$ | Always scans remaining items for min |
| **Bubble Sort** | $O(n^2)$ | $O(n^2)$ | Swaps adjacent out-of-order pairs |
| **Heap Sort** | $O(n \log n)$ | $O(n \log n)$ | Uses a [Heap](#heaps) |
| **Merge Sort** | $O(n \log n)$ | $O(n \log n)$ | Divide & conquer; uses extra $O(n)$ space |
| **Quick Sort** | $O(n \log n)$ | **$O(n^2)$** | Worst case happens with bad pivot (e.g., already sorted) |
| **Bucket Sort** | $O(n + N)$ | $O(n + N)$ | Non-comparison sort ($N =$ number of buckets) |
| **Radix Sort** | $O(d(n + k))$ | $O(d(n + k))$ | $d =$ # of digits, $k =$ base (often simplified to $O(dn)$ or $O(d)$ if $n$ is treated per pass) |

[↑ Back to Top](#quick-navigation-index)

---

## 9. Exam Practice Walkthrough

### Question 2 Walkthrough
> **Spot the pattern first:** "Insertions and removals can **only happen at the end**" is just a **[Stack (LIFO)](#stacks)** implemented at the **back** of a [Linked List](#3-linked-lists)! Every question (i to iv) is just reading the **`addLast`** and **`removeLast`** rows from the [Linked List Table](#linked-list-method-time-complexities).

* **i. Insert at end (Singly Linked List, NO `tail`):**
  * **Complexity:** **$O(n)$**
  * **Rationale:** Because there is no `tail` pointer, the only entry point is `head`. You must traverse through all $n$ nodes one by one until you reach the last node (`curr.next == null`) before attaching the new node.
* **ii. Delete at end (Singly Linked List, NO `tail`):**
  * **Complexity:** **$O(n)$**
  * **Rationale:** Without a `tail` pointer, you must start at `head` and traverse to the **second-to-last** node so you can set its `next` pointer to `null` (detaching the last node).
* **iii. Add a `tail` pointer (still Singly Linked List):**
  * **Insertion improves to $O(1)$:** You can jump straight to `tail`, set `tail.next = newNode`, and move `tail = newNode` in constant time—no traversal needed.
  * **Deletion does NOT improve — stays $O(n)$:** Even though `tail` points to the last node, you must update the **second-to-last** node's `next` pointer to `null`. Since a singly linked list only has forward pointers, you cannot move backward from `tail` and must still traverse from `head`.
* **iv. Switch to a Doubly Linked List (with `tail` pointer):**
  * **Deletion improves to $O(1)$** *(Insertion remains $O(1)$)*: Each node now has a `prev` pointer. You can jump straight to the second-to-last node via `tail.prev`, set its `next` to `null`, and update `tail = tail.prev` in constant time.
* *(Bonus Exam Insight: If the programmer had just put insertions and deletions at the **front (`head`)** instead of the end, a plain Singly Linked List with NO tail pointer would already give $O(1)$ for both!)*

---

### Question 4 Walkthrough

#### Part i: Big O from Resource Functions ($n \ge 2$)
Using the growth ranking in [Section 1](#1-big-o-notation-and-resource-functions) — keep the fastest-growing term and drop constants:
* **a)** $T(n) = 5\sqrt{n} + 3\log_2 n \rightarrow$ **$O(\sqrt{n})$** *(since $n^{1/2}$ grows faster than $\log_2 n$)*
* **b)** $T(n) = 4n^3 + 7n^2 + 2n + 1 \rightarrow$ **$O(n^3)$** *(highest power of $n$ dominates)*
* **c)** $T(n) = 500000 \rightarrow$ **$O(1)$** *(constant value independent of $n$)*
* **d)** $T(n) = 2^n + n^5 + 100 \rightarrow$ **$O(2^n)$** *(exponential always dominates any polynomial)*
