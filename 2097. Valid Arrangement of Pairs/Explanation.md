# **LeetCode 2097. Valid Arrangement of Pairs**



Hard

Java

Graph + Eulerian Path + Hierholzer's Algorithm



## **1. Understanding the problem**

You are given a 2D array `pairs`, where each pair represents a directed connection:

`[start, end]`

You need to rearrange all pairs so that:

- The ending element of the previous pair must equal the starting element of the next pair.
- Every pair must be used exactly once.
- You can return any valid arrangement.

**In simple words:** We need to connect all the given edges into one continuous path.

### **Example**

**Input:**

```
pairs = [[5,1], [4,5], [11,9], [9,4]]
```

Think of every pair as a directed edge:

## **Graph representation**

One possible continuous path is 11 → 9 → 4 → 5 → 1.

**Output:**

```
[[11,9], [9,4], [4,5], [5,1]]
```

Notice that every pair is used exactly once.

## **2. Which algorithm should we use?**

The key observation is that this problem is a **Directed Eulerian Path** problem.

An Eulerian Path is a path in a graph that visits every edge exactly once.

Here:

- Every number represents a vertex.
- Every pair `[u, v]` represents a directed edge from `u` to `v`.
- We need to traverse every edge exactly once.

We can solve this using **Hierholzer's Algorithm**.

### **Why Hierholzer's Algorithm?**

Instead of trying every possible arrangement, we:

1. Build a directed graph using an adjacency list.
2. Find the correct starting vertex.
3. Traverse edges using DFS.
4. Add vertices to the answer after all their outgoing edges are processed.
5. Reverse the resulting path.

This gives an efficient solution.

## **3. Java Solution**

```

class Solution {
    Map<Integer, Stack<Integer>> graph = new HashMap<>();
    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        // Step 1: Build graph and calculate degrees
        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.putIfAbsent(u, new Stack<>());
            graph.get(u).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Step 2: Find starting vertex
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Step 3: DFS using Hierholzer's Algorithm
        dfs(start);

        // Step 4: Reverse the path
        Collections.reverse(path);

        // Step 5: Convert path into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    private void dfs(int node) {

        Stack<Integer> neighbors = graph.get(node);

        while (neighbors != null && !neighbors.isEmpty()) {

            int next = neighbors.pop();

            dfs(next);
        }

        path.add(node);
    }
}

```

## **4. Explanation: How and Why Does It Work?**

Let's understand each step.

### **Step 1: Build the graph**

For every pair `[u, v]`, create a directed edge:

`u → v`

We use:

```
Map<Integer, Stack<Integer>> graph = new HashMap<>();
```

Why a Stack?

Because we need to efficiently remove an edge once we use it.

For example:

```
pairs = [[5,1], [4,5], [11,9], [9,4]]
```

Our graph looks like:

```
11 → 9
9  → 4
4  → 5
5  → 1
```

### **Step 2: Calculate the degree difference**

This is the most important observation.

For every vertex:

\\[ degree = outdegree - indegree \\]

Where:

- **Outdegree:** Number of outgoing edges.
- **Indegree:** Number of incoming edges.

We calculate this using:

```
degree.put(u, degree.getOrDefault(u, 0) + 1);
degree.put(v, degree.getOrDefault(v, 0) - 1);
```

Why?

Whenever an edge leaves a node, increase its degree by 1.

Whenever an edge enters a node, decrease its degree by 1.

For our example:

| Node | Outdegree | Indegree | Difference |
| ---- | --------- | -------- | ---------- |
| 11   | 1         | 0        | +1         |
| 9    | 1         | 1        | 0          |
| 4    | 1         | 1        | 0          |
| 5    | 1         | 1        | 0          |
| 1    | 0         | 1        | -1         |

**Important rule:**

- If a node has difference `+1`, it is the starting vertex.
- If a node has difference `-1`, it is the ending vertex.
- If every node has difference `0`, the graph is an Eulerian circuit, so any vertex with an outgoing edge can be the starting vertex.

Therefore:

```
int start = pairs[0][0];

for (int node : degree.keySet()) {
    if (degree.get(node) == 1) {
        start = node;
        break;
    }
}
```

We find node `11` as our starting point.

### **Step 3: DFS using Hierholzer's Algorithm**

```
private void dfs(int node) {

    Stack<Integer> neighbors = graph.get(node);

    while (neighbors != null && !neighbors.isEmpty()) {

        int next = neighbors.pop();

        dfs(next);
    }

    path.add(node);
}
```

This is where the main logic happens.

**Why do we add the node after processing all its neighbors?**

Because we want to add a node only after all its outgoing edges have been used.

Let's trace the DFS:

**DFS execution**

1. **Visit 11**

   Move to 9.
2. **Visit 9**

   Move to 4.
3. **Visit 4**

   Move to 5.
4. **Visit 5**

   Move to 1.
5. **Visit 1**

   No outgoing edges. Add 1 to the path.
6. **Backtrack**

   Add 5, then 4, then 9, then 11.

**Path before reversing:**

**1 → 5 → 4 → 9 → 11**

**Path after reversing:**

**11 → 9 → 4 → 5 → 1**

### **Step 4: Reverse the path**

```
Collections.reverse(path);
```

Why reverse?

DFS adds vertices during backtracking, so the order is opposite to the required arrangement.

Reversing gives us the correct order.

### **Step 5: Convert the path into pairs**

Our final path is:

```
[11, 9, 4, 5, 1]
```

Now every two consecutive vertices form one pair:

```
[11, 9]
[9, 4]
[4, 5]
[5, 1]
```

Java code:

```
int[][] ans = new int[pairs.length][2];

for (int i = 0; i < pairs.length; i++) {
    ans[i][0] = path.get(i);
    ans[i][1] = path.get(i + 1);
}
```

And return the answer.

## **5. Complexity Analysis**

Let `N` be the number of pairs.

| Operation             | Complexity |
| --------------------- | ---------- |
| Building graph        | O(N)       |
| Calculating degree    | O(N)       |
| Finding starting node | O(N)       |
| DFS traversal         | O(N)       |
| Reversing path        | O(N)       |
| Creating answer       | O(N)       |

**Time Complexity**

# **O(N)**

Every edge is processed exactly once.

**Space Complexity**

# **O(N)**

Graph, degree map, path and recursion stack.

## **6. Important Interview Takeaways**

Remember these concepts because they are useful in other graph problems too.

1. **Eulerian Path:** Visit every edge exactly once.
2. **Indegree and Outdegree:** Help identify the starting vertex.
3. **Hierholzer's Algorithm:** Used to construct an Eulerian path or circuit.
4. **Postorder DFS:** Add a node after processing all its outgoing edges.
5. **Reverse the result:** Because DFS builds the path during backtracking.

### **How to recognize this pattern in future problems?**

Whenever a problem says:

- Use every connection exactly once.
- Arrange directed pairs into a continuous sequence.
- The end of one pair must match the start of another.

Think about **Eulerian Path + Hierholzer's Algorithm**.

**One important Java note:** This solution uses `Stack<Integer>` and recursive DFS for simplicity. With up to \\(10^5\\) edges, recursion depth can become large in Java. An iterative Hierholzer implementation using `Deque` is safer against `StackOverflowError` in production.