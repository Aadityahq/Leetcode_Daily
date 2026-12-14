# **LeetCode 2088 – Count Fertile Pyramids in a Land**



Hard

Java

Dynamic Programming



## **1. Understand the problem**

We are given a binary matrix:

- `1` means fertile land.
- `0` means barren land.

We need to count two types of pyramids:

**Normal pyramid:** The top cell is the apex, and every row below it expands by one cell on each side.

```
    1
   111
  11111
```

**Inverse pyramid:** The bottom cell is the apex, and every row above it expands by one cell on each side.

```
  11111
   111
    1
```

There are two important conditions:

1. Every cell inside the pyramid must be `1`.
2. A pyramid must contain at least two rows.

Our task is to count all valid normal and inverse pyramids.

## **2. Think about the problem**

Let's consider this matrix:

```
grid = [
    [1, 1, 1],
    [1, 1, 1],
    [1, 1, 1]
]
```

What pyramids can we form?

For normal pyramids:

```
  1
 111
```

We can also form larger pyramids:

```
  1
 111
11111
```

But our matrix has only three columns, so the larger structure is not possible.

The important observation is that **a pyramid can only be extended if the three cells directly below its apex can support the next level.**

Instead of checking every possible pyramid independently, we can calculate the maximum height of a pyramid at every cell.

This is where Dynamic Programming helps.

## **3. Dynamic Programming intuition**

We will solve the problem in two passes:

1. Count normal pyramids.
2. Count inverse pyramids.

For both passes, we use a DP matrix.

### **Pass 1: Count normal pyramids**

Let's define:

`dp[i][j]` = maximum height of a normal pyramid whose apex is at cell `(i, j)`.

Consider:

```
      1
    1 1 1
```

If the current cell is `1`, initially its height is `1`, because a single cell itself is a structure of height one.

Now, to extend the pyramid, we need three cells in the next row:

```
       Current
           1
        /  |  \
       1   1   1
```

Why three cells?

Because the next level of a pyramid must expand on both sides.

Therefore, the recurrence becomes:

\\[ dp[i][j] = 1 + \min \begin{cases} dp[i+1][j-1]\\\ dp[i+1][j]\\\ dp[i+1][j+1] \end{cases} \\]

If any of the three neighboring positions is outside the matrix, we cannot expand.

Also, if the current cell is `0`, its DP value is `0`.

**Why do we use minimum?**

Suppose the next row has these DP values:

```
Left   = 2
Middle = 3
Right  = 1
```

Our current cell can only extend one additional level because the right side supports only one level.

So:

\\[ dp[i][j] = 1 + \min(2,3,1)=2 \\]

We take the minimum because all three sides must support the expansion.

### **How do we count pyramids?**

Suppose:

```
dp[i][j] = 4
```

This means we can form pyramids of heights:

- Height 2
- Height 3
- Height 4

We don't count height 1 because a single cell is not a valid pyramid.

Therefore:

\\[ \text{Count at cell} = dp[i][j]-1 \\]

We add this value to our answer.

**Important traversal direction:**

We process rows from bottom to top because the current cell depends on the row below it.

### **Pass 2: Count inverse pyramids**

Now we need to count inverse pyramids.

The logic is exactly the opposite.

Define:

`dp[i][j]` = maximum height of an inverse pyramid whose bottom apex is at `(i, j)`.

To extend an inverse pyramid, we need three cells in the previous row:

```
       1   1   1
         \ | /
           1
```

The recurrence becomes:

\\[ dp[i][j] = 1 + \min \begin{cases} dp[i-1][j-1]\\\ dp[i-1][j]\\\ dp[i-1][j+1] \end{cases} \\]

If the current cell is `0`, its DP value is `0`.

Again, we count:

\\[ \text{Count at cell} = dp[i][j]-1 \\]

**Important traversal direction:**

We process rows from top to bottom because the current cell depends on the row above it.

We reset the DP matrix before this second pass because now we are calculating a different type of pyramid.

## **4. Java solution**

```

class Solution {
    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        int count = 0;

        // Count normal pyramids
        // Traverse from bottom to top

        for (int i = m - 1; i >= 0; i--) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    dp[i][j] = 1;

                    if (i + 1 < m && j > 0 && j < n - 1) {

                        dp[i][j] += Math.min(
                            dp[i + 1][j - 1],
                            Math.min(
                                dp[i + 1][j],
                                dp[i + 1][j + 1]
                            )
                        );
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        // Reset DP for inverse pyramids

        dp = new int[m][n];

        // Count inverse pyramids
        // Traverse from top to bottom

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    dp[i][j] = 1;

                    if (i > 0 && j > 0 && j < n - 1) {

                        dp[i][j] += Math.min(
                            dp[i - 1][j - 1],
                            Math.min(
                                dp[i - 1][j],
                                dp[i - 1][j + 1]
                            )
                        );
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }
}

```

## **5. Dry run**

Let's take Example 2:

```
grid = [
    [1, 1, 1],
    [1, 1, 1]
]
```

**First pass: Normal pyramids**

We traverse from bottom to top.

Step 1: Bottom row.

Every cell has height `1`.

```
1  1  1
```

Step 2: Top row.

- Column 0: Cannot expand because the left neighbor is outside the matrix.
- Column 1: Can expand because all three cells below are `1`.
- Column 2: Cannot expand because the right neighbor is outside the matrix.

DP becomes:

```
1  2  1
1  1  1
```

Count:

```
(1 - 1) + (2 - 1) + (1 - 1) = 1
```

Normal pyramids = 1.

**Second pass: Inverse pyramids**

We reset DP and traverse from top to bottom.

Step 1: First row.

```
1  1  1
```

Step 2: Second row.

- Column 0: Cannot expand.
- Column 1: Can expand using all three cells above.
- Column 2: Cannot expand.

DP becomes:

```
1  1  1
1  2  1
```

Count:

```
(1 - 1) + (2 - 1) + (1 - 1) = 1
```

Inverse pyramids = 1.

**Final answer:**

\\[ 1+1=\boxed{2} \\]

## **6. Complexity analysis**

Let `m` be the number of rows and `n` be the number of columns.

| Complexity | Value               | Explanation                   |
| ---------- | ------------------- | ----------------------------- |
| Time       | \\(O(m \times n)\\) | We traverse every cell twice. |
| Space      | \\(O(m \times n)\\) | We use a 2D DP array.         |

With at most \\(10^5\\) cells, this approach is efficient.

## **7. What should you remember for interviews?**

| Concept         | Remember                                                |
| --------------- | ------------------------------------------------------- |
| Normal pyramid  | Bottom-to-top traversal                                 |
| Inverse pyramid | Top-to-bottom traversal                                 |
| DP transition   | `1 + minimum of 3 neighbors`                            |
| Invalid cell    | DP value = 0                                            |
| Counting        | `dp[i][j] - 1`                                          |
| Why minimum?    | All three neighboring structures must support expansion |

### **The core intuition**

The entire problem comes down to one idea:

**If three neighboring cells can support pyramids of heights&#x20;**`a`**,&#x20;**`b`**, and&#x20;**`c`**, the current cell can support a pyramid of height&#x20;**`1 + min(a, b, c)`**.**

We apply this idea in opposite directions to count both types.

### **Practice check**

Before moving on, try answering these without looking at the code:

1. Why do we traverse bottom-to-top for normal pyramids?
2. Why do we use `Math.min()` instead of `Math.max()`?
3. Why do we subtract `1` from the DP value?
4. Why do we reset the DP matrix before counting inverse pyramids?

If you can explain these four points in your own words, you've understood the main DP concept behind this problem.