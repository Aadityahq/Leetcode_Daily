# **LeetCode 1202 – Smallest String With Swaps**

**Approach: Disjoint Set Union (DSU) + PriorityQueue**

Let's understand the exact Java solution step by step, including **what we are doing, how we are doing it, and why we are doing it.**

## **1. Understand the problem first**

We are given:

```
String s = "dcab";

pairs = [[0,3], [1,2]];
```

Each pair represents two indices whose characters can be swapped any number of times.

Our goal is to make the string lexicographically smallest.

Expected output:

```
"bacd"
```

**Important observation:**

We cannot swap any two random characters. We can only swap characters at indices that are connected through the given pairs.

For example:

- Index 0 can swap with index 3.
- Index 1 can swap with index 2.

Therefore, we have two independent groups:

```
Group 1:  Index 0, Index 3
Group 2:  Index 1, Index 2
```

Characters can be rearranged freely within their own group because swaps can be performed any number of times.

This is why we use **DSU (Disjoint Set Union)**.

## **2. Complete Java solution**

```
class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        int[] parent = new int[n];
        int[] rank = new int[n];

        // Step 1: Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 2: Connect indices
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            union(a, b, parent, rank);
        }

        // Step 3: Group characters
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            int root = find(i, parent);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        // Step 4: Construct smallest string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {

            int root = find(i, parent);

            result.append(map.get(root).poll());
        }

        return result.toString();
    }

    // Find with path compression
    private int find(int x, int[] parent) {

        if (parent[x] != x) {
            parent[x] = find(parent[x], parent);
        }

        return parent[x];
    }

    // Union by rank
    private void union(int a, int b, int[] parent, int[] rank) {

        int rootA = find(a, parent);
        int rootB = find(b, parent);

        if (rootA == rootB) {
            return;
        }

        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        }
        else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        }
        else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }
}
```

## **3. Step-by-step explanation**

### **Step 1: Initialize DSU**

```
int n = s.length();

int[] parent = new int[n];
int[] rank = new int[n];

for (int i = 0; i < n; i++) {
    parent[i] = i;
}
```

**What are we doing?**

We are creating two arrays:

1. `parent[]` – Stores the parent of each index.
2. `rank[]` – Helps us keep the DSU tree shallow.

Initially, every index is its own parent.

For our example:

```
s = "dcab"

Index:   0  1  2  3
Char:    d  c  a  b
Parent:  0  1  2  3
Rank:    0  0  0  0
```

**Why are we doing this?**

Initially, no indices are connected.

Therefore, every index belongs to a separate component.

We initialize `parent[i] = i` because each index is initially the root of its own component.

### **Step 2: Connect indices using Union**

```
for (List<Integer> pair : pairs) {

    int a = pair.get(0);
    int b = pair.get(1);

    union(a, b, parent, rank);
}
```

**What are we doing?**

We iterate through every pair and connect the given indices.

For example:

```
pairs = [[0,3], [1,2]]
```

First iteration:

```
union(0, 3, parent, rank);
```

Second iteration:

```
union(1, 2, parent, rank);
```

Let's understand what happens inside `union()`.

#### **Understanding the Union method**

```
private void union(int a, int b, int[] parent, int[] rank) {

    int rootA = find(a, parent);
    int rootB = find(b, parent);

    if (rootA == rootB) {
        return;
    }

    if (rank[rootA] < rank[rootB]) {
        parent[rootA] = rootB;
    }
    else if (rank[rootA] > rank[rootB]) {
        parent[rootB] = rootA;
    }
    else {
        parent[rootB] = rootA;
        rank[rootA]++;
    }
}
```

**First:**

```
int rootA = find(a, parent);
int rootB = find(b, parent);
```

We find the ultimate parent of both indices.

Why?

Because we need to connect two components, not blindly connect two individual nodes.

**Second:**

```
if (rootA == rootB) {
    return;
}
```

If both indices already belong to the same component, there is nothing to merge.

**Third: Union by Rank**

```
if (rank[rootA] < rank[rootB]) {
    parent[rootA] = rootB;
}
else if (rank[rootA] > rank[rootB]) {
    parent[rootB] = rootA;
}
else {
    parent[rootB] = rootA;
    rank[rootA]++;
}
```

We attach the tree with smaller rank below the tree with larger rank.

If both ranks are equal, we attach one root below the other and increase the new root's rank.

**Why?**

To keep the DSU tree shallow so that finding the root becomes faster.

After processing both pairs, the groups are:

**Component 1**

0

3

Characters: d, b

**Component 2**

1

2

Characters: c, a

### **Step 3: Understand the Find method**

```
private int find(int x, int[] parent) {

    if (parent[x] != x) {
        parent[x] = find(parent[x], parent);
    }

    return parent[x];
}
```

**What are we doing?**

We are finding the ultimate parent (root) of an index.

For example, suppose:

```
0 → 1 → 2
```

Here, the ultimate parent of index 0 is 2.

When we call:

```
find(0, parent);
```

It returns `2`.

**Why are we using path compression?**

This line:

```
parent[x] = find(parent[x], parent);
```

Directly connects the current index to its ultimate parent.

Instead of repeatedly travelling through a long chain, future operations can reach the root much faster.

### **Step 4: Group characters using HashMap and PriorityQueue**

This is the most important part of the problem.

```
Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

for (int i = 0; i < n; i++) {

    int root = find(i, parent);

    map.putIfAbsent(root, new PriorityQueue<>());

    map.get(root).offer(s.charAt(i));
}
```

Let's understand each line.

**1. Create a HashMap**

```
Map<Integer, PriorityQueue<Character>> map = new HashMap<>();
```

Our map stores:

- Key: Root of the connected component.
- Value: PriorityQueue containing characters belonging to that component.

Why?

Because we need to collect all characters that can be swapped with each other.

**2. Find the root**

```
int root = find(i, parent);
```

We identify which component the current index belongs to.

**3. Create a PriorityQueue if it doesn't exist**

```
map.putIfAbsent(root, new PriorityQueue<>());
```

If the root is not already present in the map, we create an empty PriorityQueue for it.

Why `putIfAbsent()`?

Because multiple indices can belong to the same component. We don't want to overwrite the existing character collection.

**4. Add the character**

```
map.get(root).offer(s.charAt(i));
```

We insert the current index's character into that component's PriorityQueue.

Why PriorityQueue?

Because Java's default PriorityQueue is a min-heap. It always gives us the smallest character first when we call `poll()`.

#### **Dry run of Step 4**

Our input:

```
s = "dcab"
```

Let's process every index.

| i | Character | Root | Operation |
| - | --------- | ---- | --------- |
| 0 | d         | A    | Insert d  |
| 1 | c         | B    | Insert c  |
| 2 | a         | B    | Insert a  |
| 3 | b         | A    | Insert b  |

Our map now conceptually contains:

**HashMap**

**Key: Component A**

Root A

b

d

PriorityQueue: b comes out first, then d

**Key: Component B**

Root B

a

c

PriorityQueue: a comes out first, then c

Remember: A PriorityQueue does not necessarily store its elements in fully sorted order internally. But `poll()` always returns the smallest element.

### **Step 5: Construct the smallest string**

```
StringBuilder result = new StringBuilder();

for (int i = 0; i < n; i++) {

    int root = find(i, parent);

    result.append(map.get(root).poll());
}

return result.toString();
```

**What are we doing?**

We traverse the original string indices from left to right.

For each index:

1. Find its component.
2. Get the smallest available character from that component.
3. Remove that character from the PriorityQueue.
4. Append it to our result.

**Why are we doing this?**

Because we need the smallest possible character at every position while respecting the allowed swap groups.

#### **Complete dry run**

Initial string:

```
s = "dcab"
```

Our PriorityQueues:

```
Component A = [b, d]
Component B = [a, c]
```

Now we process each index.

| Index | Character group | `poll()` | Result |
| ----- | --------------- | -------- | ------ |
| 0     | A               | b        | b      |
| 1     | B               | a        | ba     |
| 2     | B               | c        | bac    |
| 3     | A               | d        | bacd   |

Final Answer

# **bacd**

Accepted logic

## **4. Why do we use these data structures?**

| Data structure  | Purpose              | Why?                                         |
| --------------- | -------------------- | -------------------------------------------- |
| `int[] parent`  | Store parent indices | Identify connected components                |
| `int[] rank`    | Store tree rank      | Keep DSU trees shallow                       |
| `HashMap`       | Store groups         | Associate each component with its characters |
| `PriorityQueue` | Store characters     | Retrieve smallest character efficiently      |
| `StringBuilder` | Build answer         | Efficient string construction                |

## **5. Complexity Analysis**

Let `n` be the length of the string and `m` be the number of pairs.

| Operation                          | Time complexity |
| ---------------------------------- | --------------- |
| Initialize parent and rank         | O(n)            |
| Process pairs using Union          | O(m × α(n))     |
| Group characters in PriorityQueues | O(n log n)      |
| Construct result                   | O(n × α(n))     |

Overall time complexity:

\\[ \boxed{O(n\log n+m\alpha(n))} \\]

Space complexity:

\\[ \boxed{O(n)} \\]

Here, \\(\alpha(n)\\) is the inverse Ackermann function, which is practically constant.

## **6. Important interview concepts to remember**

**1. Why DSU?**

Because we need to identify connected groups of indices.

**2. Why PriorityQueue?**

Because we need the smallest available character from each group.

**3. Why HashMap?**

Because we need to maintain a separate character collection for every connected component.

**4. Why do we call&#x20;**`poll()`**&#x20;instead of&#x20;**`peek()`**?**

`peek()` only retrieves the smallest element, whereas `poll()` retrieves and removes it.

We need to remove it because the same character cannot be assigned to multiple positions.

**5. Why can we rearrange all characters within a connected component?**

Because swaps can be performed any number of times, and connected indices can reach each other through a sequence of allowed swaps.

## **7. Test your understanding**

**Q1. Why do we use DSU in this problem?**

To sort the entire string

To identify connected groups of indices

To remove duplicate characters

To count characters

**Q2. Why do we use PriorityQueue\<Character>?**

To store indices in order

To find the largest character

To retrieve the smallest character efficiently

To remove duplicate characters

**Q3. What is the difference between poll() and peek()?**

Both remove elements

poll() removes; peek() only reads

peek() removes; poll() only reads

Both return the largest element

Check answers

**The main pattern to remember:** DSU identifies which positions can exchange characters, and PriorityQueue helps place the smallest available character at each position.