# **LeetCode 2076. Process Restricted Friend Requests**



Hard

Java

Disjoint Set Union (DSU)



## **1. Understanding the problem**

We are given:

- `n`: Total number of people, labeled from `0` to `n - 1`.
- `restrictions`: Pairs of people who can **never become friends**, either directly or indirectly.
- `requests`: Pairs of people who want to become friends.

Initially, nobody is friends with anyone.

We need to process each friend request in order and determine whether it is possible.

**Important condition:**

If two people are already connected through a chain of friendships, they belong to the same friend group.

Before accepting a request, we must check whether merging their groups would violate any restriction.

If it violates a restriction, reject the request. Otherwise, accept it and merge their groups.

## **2. Example walkthrough**

**Input:**

```
n = 5

restrictions = [[0,1], [1,2], [2,3]]

requests = [[0,4], [1,2], [3,1], [3,4]]
```

**Initially:**

Everyone is in a separate group.

INITIAL GROUPS

# **0**

# **1**

# **2**

# **3**

# **4**

### **Request 1: [0, 4]**

Can person 0 and person 4 become friends?

- Group of 0 = 0
- Group of 4 = 4
- No restriction exists between these groups.

Accepted

Now they belong to the same group:

`{0, 4}`

### **Request 2: [1, 2]**

Can person 1 and person 2 become friends?

Restriction exists:

`[1, 2]`

They cannot become friends directly or indirectly.

Rejected

Groups remain unchanged.

### **Request 3: [3, 1]**

Can person 3 and person 1 become friends?

- Group of 3 = 3
- Group of 1 = 1
- No restriction exists between these two groups.

Accepted

Now:

`{1, 3}`

### **Request 4: [3, 4]**

Can person 3 and person 4 become friends?

Let's check the groups:

- Group of 3 = 3
- Group of 4 = 4

If we merge these groups, everyone becomes connected:

`{0, 1, 3, 4}`

But restriction `[0, 1]` exists!

Therefore, merging these groups would violate the restriction.

Rejected

**Final Output:**

```
[true, false, true, false]
```

## **3. Which algorithm should we use and why?**

We should use **Disjoint Set Union (DSU)**, also called Union-Find.

Why?

Because we repeatedly need to perform two operations:

1. Find which group a person belongs to.
2. Merge two groups when a friend request is accepted.

DSU is designed specifically for these operations.

### **Understanding DSU**

DSU maintains a `parent` array.

Initially, every person is their own parent.

```
parent = [0, 1, 2, 3, 4]
```

For example, if we merge person 0 and person 4:

```
parent[4] = 0;
```

Now both people belong to the same group.

We use two functions:

**1. find(x)**

Finds the representative (root) of the group to which person `x` belongs.

**2. union(x, y)**

Merges the groups containing `x` and `y`.

We also use Path Compression to make finding roots faster.

## **4. Java Solution**

```

class Solution {

    int[] parent;

    // Find the representative of a group
    public int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    public boolean[] friendRequests(
        int n,
        int[][] restrictions,
        int[][] requests
    ) {

        parent = new int[n];

        // Initially, everyone belongs to their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        // Process each friend request
        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            // Already in the same group
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean canMerge = true;

            // Check every restriction
            for (int[] restriction : restrictions) {

                int x = restriction[0];
                int y = restriction[1];

                int rootX = find(x);
                int rootY = find(y);

                // Would merging rootU and rootV
                // violate this restriction?
                if ((rootX == rootU && rootY == rootV) ||
                    (rootX == rootV && rootY == rootU)) {

                    canMerge = false;
                    break;
                }
            }

            // Merge the groups if no restriction is violated
            if (canMerge) {
                parent[rootU] = rootV;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}

```

## **5. Understanding the most important logic**

Let's understand the condition that makes this problem tricky.

```
if ((rootX == rootU && rootY == rootV) ||
    (rootX == rootV && rootY == rootU))
```

Suppose we have:

```
restrictions = [[0, 1]]
```

And the current request is:

```
[2, 3]
```

Suppose the groups are:

```
Group A = {0, 2}
Group B = {1, 3}
```

Now we want to merge person 2 and person 3.

First, find the roots:

```
rootU = find(2); // Group A's root
rootV = find(3); // Group B's root
```

Now check the restriction `[0, 1]`:

```
rootX = find(0); // Group A's root
rootY = find(1); // Group B's root
```

The condition becomes:

```
rootX == rootU  // true
rootY == rootV  // true
```

Therefore, the condition is true.

Why?

Because merging Group A and Group B would connect restricted people 0 and 1 indirectly.

So we reject the request.

**Important:** We compare group representatives, not the original person IDs. This is what allows us to detect indirect friendships.

## **6. Why do we check whether both people already have the same root?**

```
if (rootU == rootV) {
    result[i] = true;
    continue;
}
```

Suppose:

```
Group A = {0, 1, 2}
```

A new request arrives:

```
[0, 2]
```

They are already connected through their friendship group.

The problem explicitly says that such a request is still successful.

Therefore, we return `true` without checking restrictions or merging again.

## **7. Dry Run of the core logic**

Consider:

```
n = 3

restrictions = [[0, 1]]

requests = [[0, 2], [2, 1]]
```

Initially:

```
parent = [0, 1, 2]
```

| Request | Root U | Root V | Decision |
| ------- | ------ | ------ | -------- |
| [0, 2]  | 0      | 2      | Accept   |
| [2, 1]  | 0      | 1      | Reject   |

After accepting `[0, 2]`:

```
parent = [0, 1, 0]
```

For the second request:

```
rootU = find(2); // 0
rootV = find(1); // 1
```

Restriction:

```
[0, 1]
```

Their roots match the two groups being merged.

Therefore, we reject the request.

Final result:

```
[true, false]
```

## **8. Complexity Analysis**

Let:

- `n` = Number of people.
- `R` = Number of restrictions.
- `Q` = Number of friend requests.

| Operation                         | Complexity        |
| --------------------------------- | ----------------- |
| DSU initialization                | O(n)              |
| Find operation                    | O(α(n)) amortized |
| Checking restrictions per request | O(R × α(n))       |
| Processing all requests           | O(Q × R × α(n))   |

**Overall Time Complexity:**

\\[ O(n + Q \times R \times \alpha(n)) \\]

Here, \\(\alpha(n)\\) is the inverse Ackermann function, which is practically constant.

**Space Complexity:**

\\[ O(n + Q) \\]

- Parent array: O(n)
- Result array: O(Q)

## **9. Key Takeaways**

1. DSU helps us identify which people belong to the same connected component.
2. `find()` identifies the representative of a group.
3. Before merging two groups, we must check all restrictions.
4. We compare the roots of restricted people with the roots of the groups being merged.
5. If a restriction is violated, reject the request without changing the DSU.
6. If both requested people already belong to the same group, accept immediately.

## **10. Test Your Understanding**

Try answering these three questions to make sure you understand the logic.

**Q1. Why do we compare roots instead of directly comparing person IDs?**

Because roots identify the entire friendship group

Because roots are always smaller than person IDs

Because restrictions contain only root IDs

**Q2. What happens if find(u) == find(v)?**

Reject the request

Accept the request

Check all restrictions again

**Q3. When should we merge two groups?**

Before checking restrictions

Only when no restriction is violated

Whenever the request is received

Check Answers

**Interview tip:** The most important concept in this problem is understanding that restrictions apply to entire connected components, not just individual people. That's why DSU is the right data structure.