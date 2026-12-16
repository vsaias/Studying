# Data Structures & Algorithms Revision Notes

## 1. Ranking Algorithms & Big O Notation
* **Big(O):** Mathematical notation used to classify algorithms according to **run time**.
* Know run time of **sorting & search** algorithms:
  * **Binary Search:** $O(\log n)$, but must be a sorted list
  * **Selection Sort:** $O(n^2)$
  * **$O(n \log n)$:** *(e.g., Merge Sort, Heap Sort)*
* Time complexity of **Linked Lists** (singly & doubly)
  * **Trees** (BST, AVL)

---

## 2. Linear Data Structures

### Linked Lists
* Storing objects in linear order:
  * Similar to arrays, but order is determined by **pointers**.
  * Used to implement **stacks, hash tables, and queues**.
* **Singly Linked List:** `Head -> [ 1 | next ] -> [ 2 | next ] -> [ 3 | null ]`
* **Doubly Linked List:** `null <- [ prev | 1 | next ] <-> [ prev | 2 | next ] <-> [ prev | 3 | next ] -> null` *(with `Head` and `tail` pointers)*
* **Time Complexity:**
  * **Insert:** $O(1)$
  * **Delete:** $O(n)$

### Stacks
* Like linked lists, they are **dynamic**.
* **Good for:** Tracking function calls, undo/redo.
* **Operations:** Insert (`push`) & delete (`pop`).
  * **Last-In, First-Out (LIFO):** In other words, the newest item is removed first.
* **Stack overflow & underflow:** Throw exceptions.

### Queues
* Like stacks, but remove the oldest item first *(like a line)*.
* Throw errors for adding to full or removing from empty.
* Includes `is_empty()` and `peek()`.

### Deques
* Add and remove at either end.

### Key Notes on Stacks & Queues
* With stacks & queues, you **can't**:
  1. Access middle items
  2. Rearrange items arbitrarily
  3. Efficiently search/sort items
* Implement stacks & queues with **arrays or linked lists**.
* *Reminder: Also check out slide 43, lecture 10/11.*

---

## 3. Abstract Data Types (ADT)
* **Abstract Data Types:** Mathematical model of a data structure.
  * Specifies stored data's **types, operations, and parameters**.

### Stack ADT
* `void push(T x)` — put `x` at top
* `T pop()` — remove top element
* `T peek()` — return a copy of top element
* `bool is_empty()` — returns true if stack is empty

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
* **Binary Tree:** Ordered tree where each node has at most 2 children.
  * Children are labelled **left** or **right**.
  * **Left** comes before **right** child.
* **Proper Binary Trees:** Every node has 0 or 2 children.
* **Binary Tree Facts:**
  1. A tree with $n$ nodes has min height $\log n$ & max height $n$ *(worst case)*.

---

## 5. Priority Queues & Heaps
* **Keys:** Data item used to identify/order items.
  * Items $a$ & $b$ are equal if `a.key == b.key`.
* **Priority Queue:** Like a regular queue, but only removes the smallest item *(instead of oldest)*.
  * **ADT:**
    * `void insert(T item)`
    * `void removeMin()`
    * `T min()`
    * `int size()`
    * `bool empty()`

### Heap Data Structure
* A heap is a **complete binary tree** and satisfies the **heap order property**:
  * For every node $v$, other than root, `v.key >= parent(v).key` *(every node is bigger than its parent)*.
* **Height:** Always $\lfloor \log_2 n \rfloor$ = longest path from root-to-leaf.
* **Insertion:** Worst case $O(\log n)$, best case $O(1)$
* **Removal:** Worst case $O(\log n)$, best case $O(1)$
* **Heapsort:** $O(n \log n)$

### Heap Height Proof
* Perfect Binary Tree: $n = 2^{h+1} - 1$
* Complete Binary Tree has $n = 2^h$ to $n = 2^{h+1} - 1$:
  $$\therefore 2^h \le n \le 2^{h+1} - 1$$
  $$h \log_2 2 \le \log_2 n < (h+1) \log_2 2$$
  $$h \le \log_2 n < h + 1$$
  $$\therefore \lfloor \log_2 n \rfloor = h$$

---

## 6. Maps & Hash Tables
* **Map ADT:** Mini "database" that stores `(key, value)` pairs.
* **Hash Tables:** Used to implement maps.
  * **String hash functions:**
    $$x_0 a^{k-1} + x_1 a^{k-2} + \dots + x_{k-2} a + x_{k-1}$$
  * **Horner's Rule:**
    $$x_{k-1} + a(x_{k-2} + a(x_{k-3} + \dots + a(x_2 + a(x_1 + a x_0))))$$

---

## 7. Sorting
* **Sorted order:** Least to greatest vs. **reverse sorted:** greatest to least.

| Algorithm | Time Complexity | Notes |
| :--- | :--- | :--- |
| **Insertion Sort** | $O(n^2)$ | |
| **Selection Sort** | $O(n^2)$ | |
| **Bubble Sort** | $O(n^2)$ | |
| **Heap Sort** | $O(n \log n)$ | |
| **Merge Sort** | $O(n \log n)$ | |
| **Quick Sort** | $O(n^2)$ | *(Worst case)* |
| **Bucket Sort** | $O(n + N)$ | |
| **Radix Sort** | $O(d)$ | $d = \text{\# of digits}$ |