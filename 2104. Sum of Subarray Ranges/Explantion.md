# **2104. Sum of Subarray Ranges**

**Difficulty:** Medium\
**Topics:** Array, Stack, Monotonic Stack\
**Problem Link:** [LeetCode 2104 – Sum of Subarray Ranges](https://leetcode.com/problems/sum-of-subarray-ranges/?utm_source=chatgpt.com)

## **1. Problem Explanation**

You are given an integer array `nums`. You need to find all possible non-empty contiguous subarrays and calculate the range of each subarray.

The range of a subarray is defined as:

\\[ \text{Range}=\text{Maximum Element}-\text{Minimum Element} \\]

Finally, return the sum of the ranges of all possible subarrays.

### **Example**

```
Input: nums = [1, 2, 3]
Output: 4
```

All possible subarrays

1

1 − 1 = **0**

2

2 − 2 = **0**

3

3 − 3 = **0**

1

2

2 − 1 = **1**

2

3

3 − 2 = **1**

1

2

3

3 − 1 = **2**

Maximum

Minimum

**Total sum**

# **4**

Therefore,

\\[ 0+0+0+1+1+2=4 \\]

## **2. Approach 1: Nested Loops**

### **Intuition**

The simplest approach is to generate every possible subarray and calculate its maximum and minimum elements.

However, instead of traversing each subarray separately to find its maximum and minimum, we can maintain them while expanding the subarray.

### **Java Solution**

```
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;

        for (int i = 0; i < n; i++) {
            int min = nums[i];
            int max = nums[i];

            for (int j = i; j < n; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);

                sum += (long) max - min;
            }
        }

        return sum;
    }
}
```

### **How does it work?**

- The outer loop selects the starting index of a subarray.
- The inner loop selects the ending index.
- Whenever we include a new element, we update the maximum and minimum.
- Calculate the range and add it to the total sum.
- Return the accumulated sum.

### **Dry Run**

**Input:** `nums = [1, 3, 3]`

| i | j | Subarray | Min | Max | Range | Sum |
| - | - | -------- | --- | --- | ----- | --- |
| 0 | 0 | [1]      | 1   | 1   | 0     | 0   |
| 0 | 1 | [1,3]    | 1   | 3   | 2     | 2   |
| 0 | 2 | [1,3,3]  | 1   | 3   | 2     | 4   |
| 1 | 1 | [3]      | 3   | 3   | 0     | 4   |
| 1 | 2 | [3,3]    | 3   | 3   | 0     | 4   |
| 2 | 2 | [3]      | 3   | 3   | 0     | 4   |

**Output:** `4`

### **Complexity Analysis**

- **Time Complexity:** O(n²), because we generate all possible subarrays using two nested loops.
- **Space Complexity:** O(1), because we use only a few variables.

Since the maximum array length is 1000, this approach is efficient enough for the given constraints.

## **3. Approach 2: Monotonic Stack (Optimal)**

### **Intuition**

Instead of calculating the range of every subarray individually, we can calculate the contribution of every element as a maximum and minimum across all subarrays.

We know that:

\\[ \sum(\text{max}-\text{min}) =\sum\text{max}-\sum\text{min} \\]

Therefore, we need to calculate two things:

- Sum of maximum elements of all subarrays.
- Sum of minimum elements of all subarrays.

The difference between these two sums is our answer.

### **Why use a Monotonic Stack?**

A monotonic stack helps us efficiently find the boundaries within which an element remains the maximum or minimum.

For every element `nums[i]`, we determine how many subarrays contain it as their selected maximum or minimum.

If an element has `L` possible starting positions and `R` possible ending positions, then:

\\[ \text{Number of subarrays}=L\times R \\]

\\[ \text{Contribution}=\text{nums}[i]\times L\times R \\]

### **Understanding the Contribution Formula**

Consider the array:

```
nums = [1, 3, 2]
```

Finding the contribution of element 3 as maximum

3

1

3

3

2

1

3

2

Contribution of 3

**3 × 2 × 2 = 12**

Instead of visiting these four subarrays individually, we calculate their maximum contribution directly.

## **4. Optimal Java Solution**

```
import java.util.*;

class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOfMaximums(nums) - sumOfMinimums(nums);
    }

    private long sumOfMaximums(int[] nums) {
        int n = nums.length;
        long sum = 0;

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                   (i == n || nums[stack.peek()] < nums[i])) {

                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();

                long leftCount = mid - left;
                long rightCount = i - mid;

                sum += (long) nums[mid] * leftCount * rightCount;
            }

            if (i < n) {
                stack.push(i);
            }
        }

        return sum;
    }

    private long sumOfMinimums(int[] nums) {
        int n = nums.length;
        long sum = 0;

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                   (i == n || nums[stack.peek()] > nums[i])) {

                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();

                long leftCount = mid - left;
                long rightCount = i - mid;

                sum += (long) nums[mid] * leftCount * rightCount;
            }

            if (i < n) {
                stack.push(i);
            }
        }

        return sum;
    }
}
```

## **5. Code Explanation (How and Why)**

### **Step 1: Calculate the final result**

```
return sumOfMaximums(nums) - sumOfMinimums(nums);
```

We calculate the total maximum contribution and subtract the total minimum contribution.

This gives us the sum of all subarray ranges.

### **Step 2: Create a monotonic stack**

```
Deque<Integer> stack = new ArrayDeque<>();
```

We store indices instead of actual elements because we need to calculate the distance between elements.

For maximums, we maintain a monotonically non-increasing stack.

For minimums, we maintain a monotonically non-decreasing stack.

### **Step 3: Find the right boundary**

For maximums:

```
nums[stack.peek()] < nums[i]
```

When we encounter a greater element, the element at the top of the stack cannot remain the maximum in a subarray extending to the current index.

For minimums:

```
nums[stack.peek()] > nums[i]
```

When we encounter a smaller element, the element at the top cannot remain the minimum in a subarray extending to the current index.

### **Step 4: Find the left boundary**

```
int mid = stack.pop();
int left = stack.isEmpty() ? -1 : stack.peek();
```

Here:

- `mid` represents the index whose contribution we are calculating.
- `left` represents its previous boundary.
- `i` represents its next boundary.

If the stack becomes empty, there is no previous boundary, so we use `-1`.

### **Step 5: Calculate the contribution**

```
long leftCount = mid - left;
long rightCount = i - mid;

sum += (long) nums[mid] * leftCount * rightCount;
```

`leftCount` represents the number of possible starting positions.

`rightCount` represents the number of possible ending positions.

Multiplying both gives the number of subarrays assigned to the current element as their maximum or minimum.

### **Step 6: Process remaining elements**

```
for (int i = 0; i <= n; i++)
```

Normally, we iterate until `i < n`. Here, we intentionally iterate until `i == n`.

```
i == n || ...
```

This acts as a virtual boundary and forces all remaining elements to be removed from the stack so that their contributions are also calculated.

### **Step 7: Handle duplicate elements**

We use strict comparisons:

```
// Maximum
nums[stack.peek()] < nums[i]

// Minimum
nums[stack.peek()] > nums[i]
```

This creates asymmetric boundaries for equal elements, assigning subarrays containing duplicate extrema to one occurrence instead of counting them multiple times.

For maximums, the boundaries are previous greater-or-equal and next strictly greater. For minimums, they are previous smaller-or-equal and next strictly smaller.

## **6. Dry Run of Optimal Approach**

**Input:** `nums = [1, 2, 3]`

### **Sum of maximums**

| Element   | Left count | Right count | Contribution |
| --------- | ---------- | ----------- | ------------ |
| 1         | 1          | 1           | 1            |
| 2         | 2          | 1           | 4            |
| 3         | 3          | 1           | 9            |
| **Total** |            |             | **14**       |

### **Sum of minimums**

| Element   | Left count | Right count | Contribution |
| --------- | ---------- | ----------- | ------------ |
| 1         | 1          | 3           | 3            |
| 2         | 1          | 2           | 4            |
| 3         | 1          | 1           | 3            |
| **Total** |            |             | **10**       |

Sum of maximums

**14**

Sum of minimums

**10**

Final answer

# **14 − 10 = 4**

## **7. Interactive Dry Run**

Select a subarray to understand how its maximum and minimum contribute to the final answer.

0

## **4**

1

## **-2**

2

## **-3**

3

## **4**

4

## **1**

Starting index0

Ending index4

Selected subarray: **[4, -2, -3, 4, 1]**

Maximum

# **4**

Minimum

# **-3**

Range

# **7**

All 15 possible subarrays combined

**Total sum of ranges**

# **59**

## **8. Complexity Analysis**

### **Optimal Approach**

**Time Complexity: O(n)**

Although we have a `while` loop inside a `for` loop, every element is pushed into and popped from the stack at most once in each traversal.

Therefore:

- Sum of maximums: O(n)
- Sum of minimums: O(n)
- Overall: O(n)

**Space Complexity: O(n)**

In the worst case, the monotonic stack can store all the indices of the array.

## **9. Comparison of Approaches**

| Feature             | Nested Loops         | Monotonic Stack      |
| ------------------- | -------------------- | -------------------- |
| Time complexity     | O(n²)                | O(n)                 |
| Space complexity    | O(1)                 | O(n)                 |
| Technique           | Subarray enumeration | Element contribution |
| Implementation      | Easy                 | Moderate             |
| Given constraints   | Sufficient           | Sufficient           |
| Follow-up satisfied | No                   | Yes                  |

O(1)

O(log n)

O(n)

O(n log n)

O(n²)

O(2ⁿ)

10203040506050100150200Input size nGrowth

\\(O(1):\\;\text{1},\quad O(\log_2 n):\\;\text{4}\\)

\\(O(n):\\;\text{16},\quad O(n\log_2 n):\\;\text{64}\\)

\\(O(n^2):\\;\text{256},\quad O(2^n):\\;\text{65,536}\\)

View

\\(\text{All curves}\\)\\(O(1)\\)\\(O(\log_2 n)\\)\\(O(n)\\)\\(O(n\log_2 n)\\)\\(O(n^2)\\)\\(O(2^n)\\)

\\(n\\)

48163264

Give feedback

## **10. Why do we use&#x20;**`long`**&#x20;instead of&#x20;**`int`**?**

The array can contain elements between -10⁹ and 10⁹.

The maximum possible range of a single subarray is:

\\[ 10^9-(-10^9)=2\times10^9 \\]

Adding the ranges of thousands of subarrays can easily exceed Java's integer limit of 2,147,483,647.

Therefore, we use `long` to prevent integer overflow.

## **11. Key Takeaways**

- Monotonic stacks efficiently find previous and next greater or smaller elements.
- The contribution technique avoids generating every possible subarray.
- An element's contribution depends on its value and the number of valid starting and ending positions.
- Duplicate elements require careful boundary handling.
- Always consider integer overflow when calculating large sums.

**Recommended approach:** Understand the O(n²) solution first, then practise the O(n) monotonic stack solution. The optimal approach is particularly useful for technical interviews and similar problems such as [907. Sum of Subarray Minimums](https://leetcode.com/problems/sum-of-subarray-minimums/?utm_source=chatgpt.com).

Both implementations have been explained and manually traced, but have not been executed against the LeetCode judge.