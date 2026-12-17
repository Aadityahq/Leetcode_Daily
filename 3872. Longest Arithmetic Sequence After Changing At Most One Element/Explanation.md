# **3872. Longest Arithmetic Sequence After Changing At Most One Element**

**Difficulty:** Medium\
**Topics:** Array, Dynamic Programming, Math\
**Approach:** Prefix and Suffix Arithmetic Subarrays\
**Language:** Java

## **1. Problem Explanation**

You are given an integer array `nums`. You can replace **at most one element** with any integer.

Your goal is to find the maximum length of a contiguous subarray that becomes arithmetic after performing this operation.

### **What is an arithmetic subarray?**

An arithmetic subarray is a contiguous sequence in which the difference between every pair of consecutive elements is constant.

For example:

```
nums = [2, 4, 6, 8, 10]

4 - 2  = 2
6 - 4  = 2
8 - 6  = 2
10 - 8 = 2

Common Difference = 2
Length = 5
```

The nth term is `a₁ + (n − 1)d`, where `d` is the common difference.

Remember:

- You can replace only one element.
- You can replace it with any integer, including negative integers.
- Replacement is optional.
- The selected elements must be contiguous.

## **2. Understanding the Examples**

### **Example 1**

```
Input: nums = [9, 7, 5, 10, 1]
Output: 5
```

`[9, 7, 5, 10, 1]` → `[9, 7, 5, 3, 1]`

**Maximum length = 5**

After replacing `10` with `3`, every consecutive difference becomes `-2`. Therefore, the entire array becomes arithmetic.

### **Example 2**

```
Input: nums = [1, 2, 6, 7]
Output: 3
```

Replace `nums[0] = 1` with `-2`.

```
Original: [ 1, 2, 6, 7]
Modified: [-2, 2, 6, 7]

2 - (-2) = 4
6 - 2    = 4
7 - 6    = 1
```

The longest arithmetic subarray is `[-2, 2, 6]`, with length `3`.

**Note:** The second example's supplied explanation contains a small error. The entire modified array is not arithmetic, but its first three elements are. The expected output is correct.

## **3. Brute Force Approach**

One possible approach is to consider every subarray and check whether it can become arithmetic by replacing at most one element.

However, there are approximately $n^2$ possible subarrays.

Since the maximum array size is $10^5$, even an $O(n^2)$ solution would perform approximately $10^{10}$ operations.

This would result in **Time Limit Exceeded (TLE)**.

Therefore, we need an efficient $O(n)$ solution.

## **4. Optimal Approach — Prefix and Suffix DP**

### **Intuition**

Instead of trying every possible replacement value, we calculate the lengths of existing arithmetic subarrays on both sides of each element.

We create two arrays:

- `left[i]`: Length of the longest arithmetic subarray ending at index `i`.
- `right[i]`: Length of the longest arithmetic subarray starting at index `i`.

Using these arrays, we can determine whether replacing an element allows us to extend or combine arithmetic subarrays.

### **Step 1: Calculate the left array**

If the current difference is equal to the previous difference, we extend the arithmetic subarray.

```
if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
    left[i] = left[i - 1] + 1;
} else {
    left[i] = 2;
}
```

Why do we assign `2` otherwise?

Because any two consecutive elements always form an arithmetic subarray.

### **Step 2: Calculate the right array**

We perform the same operation from right to left.

```
if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
    right[i] = right[i + 1] + 1;
} else {
    right[i] = 2;
}
```

For the first example:

| Index | 0 | 1 | 2 | 3 | 4 |
|---|---|---|---|---|---|
| nums | 9 | 7 | 5 | 10 | 1 |
| left | 1 | 2 | 3 | 2 | 2 |
| right | 3 | 2 | 2 | 2 | 1 |

left[2] = 3 because [9, 7, 5] is an arithmetic subarray ending at index 2.

### **Step 3: Consider replacing each element**

There are three possible cases.

**Case 1: Extend the left arithmetic subarray**

Replace the current element so that it follows the common difference of the left subarray.

```
[2, 4, 6, 100]
          ↓
[2, 4, 6, 8]
```

The resulting length is:

```
left[i - 1] + 1
```

**Case 2: Extend the right arithmetic subarray**

Replace the current element so that it follows the common difference of the right subarray.

```
[100, 4, 6, 8]
  ↓
[  2, 4, 6, 8]
```

The resulting length is:

```
right[i + 1] + 1
```

**Case 3: Combine the left and right arithmetic subarrays**

This is the most important case.

Suppose we want to replace `nums[i]` with a value `x`.

For the resulting subarray to be arithmetic:

$ x-nums[i-1]=nums[i+1]-x $

Rearranging:

$ x=\frac{nums[i-1]+nums[i+1]}{2} $

Therefore, the required common difference is:

$ d=\frac{nums[i+1]-nums[i-1]}{2} $

The difference between the two neighbouring elements must be divisible by `2`, because the replacement must be an integer.

For neighbours 5 and 1, the midpoint is 3 and the common difference is −2.

We also need to check whether the existing left and right subarrays have the same common difference `d`.

If a side does not match the required difference, we can still include its immediate neighbouring element.

The combined length becomes:

```
leftLength + 1 + rightLength
```

## **5. Java Solution**

```java
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Calculate arithmetic lengths from left
        left[0] = 1;
        left[1] = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {

                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // Step 2: Calculate arithmetic lengths from right
        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {

                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 2;

        // Step 3: Consider every possible replacement index
        for (int i = 0; i < n; i++) {

            // Case 1: Without any replacement
            ans = Math.max(ans, left[i]);

            // Case 2: Extend the left subarray
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Case 3: Extend the right subarray
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Case 4: Combine left and right subarrays
            if (i > 0 && i < n - 1) {

                int diff = nums[i + 1] - nums[i - 1];

                // Replacement must be an integer
                if (diff % 2 != 0) {
                    continue;
                }

                int d = diff / 2;

                int l = 1;
                int r = 1;

                // Check compatibility with the left side
                if (i >= 2 &&
                    nums[i - 1] - nums[i - 2] == d) {

                    l = left[i - 1];
                }

                // Check compatibility with the right side
                if (i + 2 < n &&
                    nums[i + 2] - nums[i + 1] == d) {

                    r = right[i + 1];
                }

                ans = Math.max(ans, l + 1 + r);
            }
        }

        return ans;
    }
}
```

## **6. Code Explanation — How and Why**

### **Why do we use two arrays?**

```
int[] left = new int[n];
int[] right = new int[n];
```

These arrays store the lengths of previously calculated arithmetic subarrays.

Without these arrays, we would repeatedly traverse the left and right portions for every replacement index.

Precomputing them allows us to retrieve the required lengths in constant time, `O(1)`.

### **Why do we initialize **`l`** and **`r`** with 1?**

```
int l = 1;
int r = 1;
```

Even if the common differences of the existing arithmetic subarrays do not match `d`, we can still use the immediate neighbouring elements.

For example:

```
[1, 5, 100, 9, 15]
```

Replacing `100` with `7` gives:

```
[1, 5, 7, 9, 15]
```

The arithmetic subarray `[5, 7, 9]` is valid even though neither surrounding arithmetic subarray can be fully included.

### **Why check divisibility by 2?**

```
if (diff % 2 != 0) {
    continue;
}
```

Consider:

```
[2, 100, 7]
```

The required replacement is:

$ x=\frac{2+7}{2}=4.5 $

But we are only allowed to replace an element with an integer.

Therefore, combining both sides is impossible in this case.

### **Why check the common difference on both sides?**

```
if (i >= 2 &&
    nums[i - 1] - nums[i - 2] == d) {
    l = left[i - 1];
}
```

Having an arithmetic subarray on the left does not guarantee that it can be combined with the right subarray.

Their common differences must also match the difference created by the replacement.

The same logic applies to the right side.

### **Why add 1 when combining?**

```
ans = Math.max(ans, l + 1 + r);
```

Here:

- `l` represents the valid left subarray length.
- `1` represents the replaced element.
- `r` represents the valid right subarray length.

Together, they form one continuous arithmetic subarray.

## **7. Dry Run**

Using `[9, 7, 5, 10, 1]`, consider each replacement position.

### **Complete iteration table**

| Index | Element | Extend left | Extend right | Combine | Answer |
| ----- | ------- | ----------- | ------------ | ------- | ------ |
| 0     | 9       | —           | 3            | —       | 3      |
| 1     | 7       | 2           | 3            | 3       | 3      |
| 2     | 5       | 3           | 3            | —       | 3      |
| 3     | 10      | 4           | 2            | 5       | 5      |
| 4     | 1       | 3           | —            | —       | 5      |

At index `3`:

```
diff = nums[4] - nums[2]
     = 1 - 5
     = -4

d = -4 / 2
  = -2

l = left[2] = 3
r = 1

ans = max(4, 3 + 1 + 1)
    = 5
```

Final output:

```
5
```

## **8. Complexity Analysis**

| Operation                      | Complexity |
| ------------------------------ | ---------- |
| Calculate left array           | O(n)       |
| Calculate right array          | O(n)       |
| Evaluate replacement positions | O(n)       |
| Total time complexity          | **O(n)**   |
| Auxiliary space complexity     | **O(n)**   |

**Time Complexity:** $O(n)$

We traverse the array three times. Each operation inside the loops takes constant time.

**Space Complexity:** $O(n)$

We use two auxiliary arrays, each of size `n`.

## **9. Edge Cases**

| Input            | Output | Reason                      |
| ---------------- | ------ | --------------------------- |
| `[2,4,6,8]`      | 4      | Already arithmetic          |
| `[5,5,5,5]`      | 4      | Common difference is zero   |
| `[8,6,4,2]`      | 4      | Negative common difference  |
| `[100,2,4,6]`    | 4      | Replace first element       |
| `[2,4,6,100]`    | 4      | Replace last element        |
| `[2,4,100,8,10]` | 5      | Replace middle element      |
| `[1,2,6,7]`      | 3      | Cannot combine all elements |

## **10. Why This Approach Works**

Every possible optimal arithmetic subarray must belong to one of four cases:

- No element is replaced.
- The first element of the selected subarray is replaced.
- The last element of the selected subarray is replaced.
- An intermediate element is replaced to connect two arithmetic subarrays.

Our algorithm evaluates all four possibilities for every index.

Since the prefix and suffix arrays already contain the maximum arithmetic lengths, we can evaluate each replacement in constant time without missing any valid solution.

## **11. Key Takeaways**

- Any two consecutive elements form an arithmetic subarray.
- Prefix and suffix DP avoids repeated calculations.
- Replacing a middle element requires the neighbouring difference to be even.
- Both sides must have compatible common differences before combining.
- Precomputation reduces the solution to linear time.

**Final complexity:** `O(n)` time and `O(n)` space.
