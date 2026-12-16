# **3738. Longest Non-Decreasing Subarray After Replacing at Most One Element**

**Difficulty:** Medium\
**Approach:** Dynamic Programming (Prefix and Suffix)\
**Time Complexity:** O(n)\
**Space Complexity:** O(n)

## **1. Understanding the problem**

We are given an integer array `nums`. We can replace **at most one element** with any integer of our choice.

Our objective is to find the maximum possible length of a contiguous non-decreasing subarray after performing this operation.

A subarray is non-decreasing when:

```
nums[i] >= nums[i - 1]
```

Remember that a subarray must contain contiguous elements.

### **Example**

```
Input: nums = [1, 2, 3, 1, 2]
```

Replacing `nums[3]` with `3` gives `[1, 2, 3, 3, 2]`. The first four elements form the longest non-decreasing subarray, so the answer is **4**.

## **2. Optimal Java solution**

```java
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        right[n - 1] = 1;

        // Calculate longest non-decreasing
        // subarray ending at each index
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Calculate longest non-decreasing
        // subarray starting at each index
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {

            // Without replacing any element
            ans = Math.max(ans, left[i]);

            // Replace current element and extend left
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Replace current element and extend right
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Replace current element and merge both sides
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans,
                    left[i - 1] + 1 + right[i + 1]);
            }
        }

        return ans;
    }
}
```

## **3. Approach and intuition**

Instead of trying every possible replacement value, we calculate the longest non-decreasing subarray on both sides of every element.

We create two arrays:

- `left[i]`: Length of the longest non-decreasing subarray ending at index `i`.
- `right[i]`: Length of the longest non-decreasing subarray starting at index `i`.

Using these arrays, we can calculate the maximum possible length after replacing any element in constant time.

### **Step 1: Calculate the left array**

```
left[0] = 1;

for (int i = 1; i < n; i++) {
    if (nums[i] >= nums[i - 1]) {
        left[i] = left[i - 1] + 1;
    } else {
        left[i] = 1;
    }
}
```

If the current element is greater than or equal to the previous element, we extend the existing non-decreasing subarray. Otherwise, we start a new subarray of length 1.

### **Step 2. Calculate the right array**

Scan from right to left. Set `right[n - 1] = 1`. If `nums[i] <= nums[i + 1]`, set `right[i] = 1 + right[i + 1]`. Otherwise, set it to 1.

### **Step 3. Check each replacement**

For every index `i`, consider four possibilities.

- Keep the original run ending at `i`, with length `left[i]`.
- If a left neighbor exists, copy its value to extend the left run to `left[i - 1] + 1`.
- If a right neighbor exists, copy its value to extend the right run to `1 + right[i + 1]`.
- If both neighbors exist and `nums[i - 1] <= nums[i + 1]`, copying the left neighbor joins both runs. The length is `left[i - 1] + 1 + right[i + 1]`.

For example, replacing `9` with `3` in `[1, 2, 9, 4, 5]` joins two runs of length 2 into one run of length 5.

## **4. Dry run**

```
nums  = [1, 2, 3, 1, 2]
left  = [1, 2, 3, 1, 2]
right = [3, 2, 1, 2, 1]
```

| Index | Element | Extend left | Extend right | Merge | Maximum |
| ----- | ------- | ----------- | ------------ | ----- | ------- |
| 0     | 1       | —           | 3            | —     | 3       |
| 1     | 2       | 2           | 2            | 3     | 3       |
| 2     | 3       | 3           | 3            | —     | 3       |
| 3     | 1       | 4           | 2            | —     | 4       |
| 4     | 2       | 2           | —            | —     | 2       |

At index `3`, replacing `1` with `3` gives us the longest non-decreasing subarray of length `4`.

**Final answer: 4**

## **5. Why does this solution work?**

Any optimal non-decreasing subarray must fall into one of the four cases:

- It contains no replaced element.
- The replaced element is at the end.
- The replaced element is at the beginning.
- The replaced element connects two non-decreasing subarrays.

Our algorithm checks all four possibilities for every index. Therefore, no possible optimal subarray is missed.

## **6. Complexity analysis**

| Operation                  | Complexity |
| -------------------------- | ---------- |
| Construct left array       | O(n)       |
| Construct right array      | O(n)       |
| Check all replacements     | O(n)       |
| Total time complexity      | **O(n)**   |
| Auxiliary space complexity | **O(n)**   |

The solution uses two auxiliary arrays to keep the implementation simple and understandable. It does not need to modify the original array or try individual replacement values.

**Key takeaway:** Whenever a problem allows replacing one element to connect two contiguous sequences, consider using prefix and suffix arrays to efficiently calculate the contribution from both sides.
