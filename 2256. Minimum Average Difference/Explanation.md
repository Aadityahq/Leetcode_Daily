# **LeetCode 2256: Minimum Average Difference**

**Difficulty:** Medium\
**Pattern:** Prefix Sum + Suffix Sum\
**Goal:** Find the index where the difference between the left and right averages is minimum.

## **1. Understanding the problem**

You are given an integer array `nums`.

For every index `i`, you need to calculate two averages:

1. **Left Average:** Average of all elements from index `0` to `i`.
2. **Right Average:** Average of all elements from index `i + 1` to `n - 1`.

Then calculate the absolute difference between these two averages.

Return the index where this difference is minimum.

**Important rules:**

- Both averages use integer division (round down).
- If the right side has no elements, its average is `0`.
- If multiple indices have the same minimum difference, return the smallest index.

## **2. Example walkthrough**

Input:

```
nums = [2, 5, 3, 9, 5, 3]
```

Let's calculate the averages for each index.

| Index | Left elements | Left avg | Right elements | Right avg | Difference |
| ----- | ------------- | -------- | -------------- | --------- | ---------- |
| 0     | [2]           | 2        | [5,3,9,5,3]    | 5         | 3          |
| 1     | [2,5]         | 3        | [3,9,5,3]      | 5         | 2          |
| 2     | [2,5,3]       | 3        | [9,5,3]        | 5         | 2          |
| 3     | [2,5,3,9]     | 4        | [5,3]          | 4         | 0          |
| 4     | [2,5,3,9,5]   | 4        | [3]            | 3         | 1          |
| 5     | [2,5,3,9,5,3] | 4        | []             | 0         | 4          |

The minimum difference is `0`, which occurs at index `3`.

Output:

```
3
```

## **3. Java solution (Optimal – Prefix Sum)**



Optimal Solution

O(n) Time



```
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long totalSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;

        int ans = 0;

        for (int i = 0; i < n; i++) {

            // Calculate left sum
            leftSum += nums[i];

            // Calculate left average
            long leftAvg = leftSum / (i + 1);

            // Calculate right sum
            long rightSum = totalSum - leftSum;

            // Calculate right average
            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = rightSum / (n - i - 1);
            }

            // Calculate absolute difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Update minimum difference
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}
```

## **4. Explanation: How and why does this solution work?**

Let's understand the logic step by step.

### **Step 1: Calculate the total sum**

```
long totalSum = 0;

for (int num : nums) {
    totalSum += num;
}
```

First, calculate the sum of the entire array.

For our example:

```
nums = [2, 5, 3, 9, 5, 3]

totalSum = 27
```

**Why do we need this?**

Because we can calculate the right-side sum without traversing the right side again.

The formula is:

\\[ RightSum = TotalSum - LeftSum \\]

This saves unnecessary iterations.

### **Step 2: Maintain the left sum**

```
long leftSum = 0;
```

We use `leftSum` to maintain the sum of elements from index `0` to the current index.

Inside the loop:

```
leftSum += nums[i];
```

For example:

| Index | Current element | Left sum |
| ----- | --------------- | -------- |
| 0     | 2               | 2        |
| 1     | 5               | 7        |
| 2     | 3               | 10       |
| 3     | 9               | 19       |
| 4     | 5               | 24       |
| 5     | 3               | 27       |

**Why use this approach?**

Instead of calculating the left sum again and again, we simply add the current element.

This makes the solution efficient.

### **Step 3: Calculate the left average**

```
long leftAvg = leftSum / (i + 1);
```

Why `i + 1`?

Because the array is 0-indexed.

For example:

- Index 0 contains 1 element.
- Index 1 contains 2 elements.
- Index 2 contains 3 elements.

Therefore, the number of elements on the left side, including the current index, is `i + 1`.

Example:

At index `2`:

```
leftSum = 10

leftAvg = 10 / 3 = 3
```

Remember: Java performs integer division here, so the decimal part is discarded.

### **Step 4: Calculate the right sum**

```
long rightSum = totalSum - leftSum;
```

We already know:

```
totalSum = 27
leftSum = 19
```

At index `3`:

```
rightSum = 27 - 19 = 8
```

The remaining elements are `[5, 3]`.

### **Step 5: Calculate the right average**

```
long rightAvg = 0;

if (i != n - 1) {
    rightAvg = rightSum / (n - i - 1);
}
```

Why `n - i - 1`?

Because we need the number of elements remaining after the current index.

For example:

```
n = 6
i = 3

rightCount = 6 - 3 - 1
           = 2
```

Therefore:

```
rightAvg = 8 / 2 = 4
```

**Why is there an if condition?**

At the last index, there are no elements on the right side.

For example:

```
nums = [2, 5, 3, 9, 5, 3]

i = 5
```

The right side is empty.

According to the problem, the average of an empty array is `0`.

Without the condition, we would divide by zero.

### **Step 6: Calculate the absolute difference**

```
long diff = Math.abs(leftAvg - rightAvg);
```

At index `3`:

```
leftAvg = 4
rightAvg = 4

diff = Math.abs(4 - 4)
     = 0
```

We use `Math.abs()` because the problem asks for the absolute difference.

\\(|x|\\)

\\(\lvert \text{-3} \rvert = \text{3}\\)

|x| = −xDistance from 0-6-5-4-3-2-10123456xDrag the point left or right

Give feedback

### **Step 7: Find the minimum difference**

```
if (diff < minDiff) {
    minDiff = diff;
    ans = i;
}
```

Initially:

```
minDiff = Long.MAX_VALUE;
ans = 0;
```

Whenever we find a smaller difference, we update:

- `minDiff` → smallest difference found so far.
- `ans` → index where that difference occurred.

**Important: Why use&#x20;**`<`**&#x20;instead of&#x20;**`<=`**?**

Because the problem says if multiple indices have the same minimum difference, return the smallest index.

Using `<` ensures that we don't overwrite an earlier index when the same minimum difference occurs again.

Finally:

```
return ans;
```

## **5. Dry run**

For `nums = [2, 5, 3, 9, 5, 3]`:

| i | Left sum | Right sum | Left avg | Right avg | Diff | minDiff |
| - | -------- | --------- | -------- | --------- | ---- | ------- |
| 0 | 2        | 25        | 2        | 5         | 3    | 3       |
| 1 | 7        | 20        | 3        | 5         | 2    | 2       |
| 2 | 10       | 17        | 3        | 5         | 2    | 2       |
| 3 | 19       | 8         | 4        | 4         | 0    | 0       |
| 4 | 24       | 3         | 4        | 3         | 1    | 0       |
| 5 | 27       | 0         | 4        | 0         | 4    | 0       |

Final Answer: 3

## **6. Complexity analysis**

| Complexity | Value | Reason                                              |
| ---------- | ----- | --------------------------------------------------- |
| Time       | O(n)  | One loop for total sum and one loop for all indices |
| Space      | O(1)  | Only a few variables are used                       |

**Why do we use&#x20;**`long`**&#x20;instead of&#x20;**`int`**?**

The constraints allow:

- Array length = `100000`
- Maximum element = `100000`

Maximum possible sum:

\\[ 100000 \times 100000 = 10^{10} \\]

This exceeds the maximum value of Java `int` (approximately \\(2.147 \times 10^9\\)).

Therefore, we use `long` for sums and differences to avoid integer overflow.

## **7. What you should remember from this problem**

This problem teaches an important DSA pattern: **Prefix Sum**.

The main idea is:

1. Calculate the total sum once.
2. Maintain the left sum while traversing the array.
3. Calculate the right sum using `totalSum - leftSum`.
4. Calculate both averages.
5. Update the minimum difference and answer index.

**Interview takeaway:** Whenever a problem asks you to repeatedly calculate the sum of elements on the left and right sides of an array, think about Prefix Sum. You can often avoid nested loops and solve it in O(n) time.