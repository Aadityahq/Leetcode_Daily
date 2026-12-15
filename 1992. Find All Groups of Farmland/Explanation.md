# **LeetCode 1992 – Find All Groups of Farmland**

**Difficulty:** Medium\
**Topic:** Matrix, DFS, Array Traversal\
**Approach:** Iterative Traversal (Without DFS/BFS)

## **1. Understanding the problem**

We are given a 2D binary matrix called `land`.

- `1` represents farmland.
- `0` represents forest.

Our task is to find every rectangular group of farmland and return the coordinates of its **top-left and bottom-right corners**.

The answer for each group should be:

`[r1, c1, r2, c2]`

Where:

- `r1` = starting row
- `c1` = starting column
- `r2` = ending row
- `c2` = ending column

**Important observations:**

1. Every farmland group is rectangular.
2. No two groups are adjacent in four directions (up, down, left, right).
3. We can return the groups in any order.

## **2. Java Solution**

```

class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int r1 = i;
                    int c1 = j;

                    int r2 = i;
                    int c2 = j;

                    // Find the bottom-right corner
                    while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                        r2++;
                    }

                    while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                        c2++;
                    }

                    result.add(new int[]{r1, c1, r2, c2});

                    // Mark the entire group as visited
                    for (int row = r1; row <= r2; row++) {
                        for (int col = c1; col <= c2; col++) {
                            land[row][col] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}

```

**Note:** Add `import java.util.*;` if you are running this outside LeetCode.

## **3. Explanation: How and Why?**

Let's understand the approach using Example 1.

**Input:**

```
land = new int[][] {
    {1, 0, 0},
    {0, 1, 1},
    {0, 1, 1}
};
```

Our matrix looks like this:

## **Farmland matrix**

# **1**

0,0

# **0**

0,1

# **0**

0,2

# **0**

1,0

# **1**

1,1

# **1**

1,2

# **0**

2,0

# **1**

2,1

# **1**

2,2

Farmland (1)

Forest (0)

### **Step 1: Traverse the matrix**

We use two nested loops:

```
for (int i = 0; i < m; i++) {
    for (int j = 0; j < n; j++) {
```

These loops visit every cell in the matrix.

Whenever we find `land[i][j] == 1`, we have found the starting point of a new farmland group.

Why is it the top-left corner?

Because we traverse from top to bottom and left to right. Since groups cannot be adjacent, the first unvisited farmland cell we encounter in a group is its top-left corner.

### **Step 2: Store the starting coordinates**

```
int r1 = i;
int c1 = j;

int r2 = i;
int c2 = j;
```

Initially, we assume the group contains only one cell.

- `(r1, c1)` represents the top-left corner.
- `(r2, c2)` will eventually represent the bottom-right corner.

### **Step 3: Find the bottom row**

```
while (r2 + 1 < m && land[r2 + 1][j] == 1) {
    r2++;
}
```

We move downward in the same column as the starting cell.

We continue as long as:

- We haven't reached the matrix boundary.
- The next cell contains `1`.

For the second group:

```
0 1 1
0 1 1
```

Starting from `(1,1)`, we move down until we reach row `2`.

Therefore:

`r2 = 2`

### **Step 4: Find the rightmost column**

```
while (c2 + 1 < n && land[i][c2 + 1] == 1) {
    c2++;
}
```

Now we move right along the starting row.

We continue while the next cell contains `1`.

For the second group, we move from column `1` to column `2`.

Therefore:

`c2 = 2`

Now we have all four coordinates:

```
[1, 1, 2, 2]
```

### **Step 5: Store the group**

```
result.add(new int[]{r1, c1, r2, c2});
```

We add the coordinates of the current farmland group to our result list.

### **Step 6: Mark the group as visited**

```
for (int row = r1; row <= r2; row++) {
    for (int col = c1; col <= c2; col++) {
        land[row][col] = 0;
    }
}
```

Why do we do this?

Suppose we don't mark the cells as visited. When the outer loops reach another `1` inside the same rectangle, we might identify the same group again.

By changing all its cells to `0`, we ensure that we process each group only once.

### **Step 7: Convert the result into a 2D array**

```
return result.toArray(new int[result.size()][]);
```

LeetCode expects an `int[][]`, but we stored our answers in an `ArrayList<int[]>`.

This converts the list into the required 2D array.

## **4. Dry Run**

For the given input:

```
1 0 0
0 1 1
0 1 1
```

| Starting cell | Bottom-right | Stored result |
| ------------- | ------------ | ------------- |
| (0,0)         | (0,0)        | [0,0,0,0]     |
| (1,1)         | (2,2)        | [1,1,2,2]     |

Final output:

```
[[0,0,0,0],
 [1,1,2,2]]
```

## **5. Complexity Analysis**

Let `m` be the number of rows and `n` be the number of columns.

| Complexity     | Explanation                                                                      |
| -------------- | -------------------------------------------------------------------------------- |
| Time: O(m × n) | Every matrix cell is visited and each farmland cell is marked zero at most once. |
| Space: O(k)    | We store `k` farmland groups in the result list.                                 |

The auxiliary space excluding the output is **O(1)** because we don't use an additional visited matrix or recursion stack.

## **6. Important Interview Concepts**

Remember these three things:

1. **Why does the first&#x20;**`1`**&#x20;represent the top-left corner?**\
   Because we traverse row by row, from left to right. The groups are rectangular and non-adjacent.
2. **Why do we mark cells as zero?**\
   To avoid processing the same farmland group multiple times.
3. **Why don't we need DFS or BFS?**\
   Because the problem guarantees that every group is rectangular. We can directly determine its boundaries by moving down and right.

## **7. Test Your Understanding**

**Quick practice**

0/3 answered

**1. Why do we start searching for a group from the first encountered 1?**

Because it is always the bottom-right corner

Because row-wise traversal finds its top-left corner first

Because every group has only one row

**2. Why do we mark the entire rectangle as 0?**

To reduce matrix dimensions

To avoid processing the same group again

To calculate the bottom-right corner

**3. What is the time complexity?**

O(m + n)

O(m × n)

O(m × n × k)

Check answers

**My recommendation:** For this problem, focus on understanding why rectangular shape + non-adjacent groups makes DFS/BFS unnecessary. This is the key observation that simplifies the solution.