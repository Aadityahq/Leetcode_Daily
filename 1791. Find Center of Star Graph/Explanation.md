# 1791. Find Center of Star Graph

**Difficulty:** Easy  
**Topics:** Graph, Greedy, Observation  
**Problem Link:** [LeetCode 1791](https://leetcode.com/problems/find-center-of-star-graph/)

## 1. Understanding the Problem

You are given an undirected star graph containing `n` nodes and `n - 1` edges.

A **star graph** has the following properties:

- There is exactly one center node.
- The center node is connected to every other node.
- Every other node is connected only to the center node.
- Every edge contains the center node.

Your task is to find and return the center node.

### Example 1

**Input:**

```java
edges = [[1,2],[2,3],[4,2]]
```

**Graph representation:**

```mermaid
graph TD
    A((1)) --- B((2))
    B --- C((3))
    B --- D((4))
    style B fill:#22c55e,color:#fff,stroke:#15803d,stroke-width:3px
```

| Node | Connected Nodes | Degree |
|---|---|---|
| 1 | 2 | 1 |
| **2** | **1, 3, 4** | **3** |
| 3 | 2 | 1 |
| 4 | 2 | 1 |

Node `2` is connected to every other node.

**Output:** `2`

### Example 2

**Input:**

```java
edges = [[1,2],[5,1],[1,3],[1,4]]
```

```mermaid
graph TD
    A((2)) --- B((1))
    C((5)) --- B
    B --- D((3))
    B --- E((4))
    style B fill:#22c55e,color:#fff,stroke:#15803d,stroke-width:3px
```

Node `1` appears in every edge.

**Output:** `1`

---

## 2. Approach 1 — Degree Counting (Brute Force)

### Intuition

The degree of a node is the number of edges connected to it.

In a star graph containing `n` nodes:

- The center node has a degree of `n - 1`.
- Every other node has a degree of `1`.

We can count the degree of each node using an array and return the node whose degree is `n - 1`.

### Java Solution

```java
class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 1;
        int[] degree = new int[n + 1];

        // Count the degree of each node
        for (int[] edge : edges) {
            degree[edge[0]]++;
            degree[edge[1]]++;
        }

        // Find the center node
        for (int i = 1; i <= n; i++) {
            if (degree[i] == n - 1) {
                return i;
            }
        }

        return -1;
    }
}
```

### Complexity Analysis

- **Time Complexity:** `O(n)` — We traverse all edges and then all nodes.
- **Space Complexity:** `O(n)` — We use an additional degree array.

Can we solve this without traversing the entire graph?

Yes, by observing a special property of star graphs.

---

## 3. Approach 2 — Common Node in First Two Edges (Optimal) ⭐

### Intuition

The most important observation is that **every edge in a star graph contains the center node.**

Therefore, if we take any two distinct edges, the common node between them must be the center.

Consider the following input.

```java
edges = [[1,2],[2,3],[4,2]]
```

Take only the first two edges.

```java
edges[0] = [1,2]
edges[1] = [2,3]
```

| Edge | First Node | Second Node |
|---|---|---|
| `edges[0]` | 1 | **2** |
| `edges[1]` | **2** | 3 |

The common node is `2`.

Therefore, `2` must be the center.

We don't even need to check the remaining edges.

---

## 4. Optimal Java Solution

```java
class Solution {
    public int findCenter(int[][] edges) {
        int a = edges[0][0];
        int b = edges[0][1];

        if (a == edges[1][0] || a == edges[1][1]) {
            return a;
        }

        return b;
    }
}
```

---

## 5. Step-by-Step Code Explanation

### Step 1 — Extract the first edge

```java
int a = edges[0][0];
int b = edges[0][1];
```

Suppose we have the following input.

```java
edges = [[1,2],[2,3],[4,2]]
```

Then:

```java
a = 1;
b = 2;
```

Since every edge contains the center node, either `a` or `b` must be the center.

### Step 2 — Check whether `a` exists in the second edge

```java
if (a == edges[1][0] || a == edges[1][1]) {
    return a;
}
```

We check whether the first node of the first edge is present in either position of the second edge.

```java
a = 1;

edges[1][0] = 2;
edges[1][1] = 3;
```

The condition becomes:

```java
if (1 == 2 || 1 == 3)
```

```java
if (false || false)
```

The condition is false.

Therefore, `a` is not the center.

### Step 3 — Return `b`

```java
return b;
```

We already know that either `a` or `b` must be the center.

Since `a` is eliminated, `b` must be the center.

```java
return 2;
```

**Final Output:** `2`

---

## 6. Dry Run

### Example 1

```java
edges = [[1,2],[2,3],[4,2]]
```

| Step | Operation | Result |
|---|---|---|
| 1 | `a = edges[0][0]` | 1 |
| 2 | `b = edges[0][1]` | 2 |
| 3 | `a == edges[1][0]` | `1 == 2` → false |
| 4 | `a == edges[1][1]` | `1 == 3` → false |
| 5 | `false \|\| false` | false |
| 6 | `return b` | **2** |

### Example 2

```java
edges = [[1,2],[5,1],[1,3],[1,4]]
```

| Step | Operation | Result |
|---|---|---|
| 1 | `a = edges[0][0]` | 1 |
| 2 | `b = edges[0][1]` | 2 |
| 3 | `a == edges[1][0]` | `1 == 5` → false |
| 4 | `a == edges[1][1]` | `1 == 1` → true |
| 5 | `false \|\| true` | true |
| 6 | `return a` | **1** |

---

## 7. Why Does This Approach Work?

Let's assume that the center node is `C`.

Every edge in a valid star graph must follow one of these formats.

```java
[C, X]
[X, C]
```

Where `X` represents a non-center node.

If we select two distinct edges, there are four possible arrangements.

| First Edge | Second Edge | Common Node |
|---|---|---|
| `[C, X]` | `[C, Y]` | C |
| `[C, X]` | `[Y, C]` | C |
| `[X, C]` | `[C, Y]` | C |
| `[X, C]` | `[Y, C]` | C |

In every possible arrangement, the common node is always `C`.

This is guaranteed because:

- The center node appears in every edge.
- Every non-center node appears in exactly one edge.
- Two distinct edges share exactly one node.
- The problem guarantees a valid star graph.
- Since `n >= 3`, there will always be at least two edges.

Therefore, checking only the first two edges is sufficient to find the center.

---

## 8. Complexity Analysis

### Time Complexity — O(1)

We perform a fixed number of operations.

- Access the first edge.
- Access the second edge.
- Perform at most two comparisons.
- Return the answer.

Even if the graph contains `100,000` nodes, we perform the same number of operations.

### Space Complexity — O(1)

We only use two integer variables, `a` and `b`.

No additional arrays, HashMaps, or graph traversal structures are required.

---

## 9. Shorter Java Solution Using Ternary Operator

```java
class Solution {
    public int findCenter(int[][] edges) {
        return (edges[0][0] == edges[1][0] ||
                edges[0][0] == edges[1][1])
                ? edges[0][0] : edges[0][1];
    }
}
```

Both optimal implementations have the same time and space complexity.

## 10. Comparison of Approaches

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Degree Counting | O(n) | O(n) |
| Common Node Observation | **O(1)** | **O(1)** |

## 11. How to Explain in an Interview

> Since the input is guaranteed to be a valid star graph, every edge must contain the center node, and every non-center node appears only once. Therefore, any two distinct edges will share exactly one common node, which must be the center. I compare the first endpoint of the first edge with both endpoints of the second edge. If it matches, I return it. Otherwise, I return the second endpoint of the first edge. This gives O(1) time and O(1) space complexity.

**Key learning:** Before applying graph traversal algorithms like BFS or DFS, always check whether the given graph has a special structural property that can simplify the solution.