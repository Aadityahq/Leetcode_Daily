# **LeetCode 3732 – Maximum Product of Three Elements After One Replacement**

**Java Approach: Sorting + Greedy**

Let's understand the problem and the corrected `maxProduct()` solution step by step, including why we use each condition.

## **1. Problem understanding**

We are given an integer array `nums`.

We must:

1. Replace exactly one element with any integer from `-100000` to `100000`.
2. Select three elements from distinct indices.
3. Find the maximum possible product of those three elements.

**Important:** We must replace exactly one element, but we don't necessarily have to include the replaced element in our selected three elements.

### **Example**

```
nums = [-4, -2, -1, -3]
```

We can replace `-2` with `100000`.

```
Modified array = [-4, 100000, -1, -3]

Product = (-4) * 100000 * (-3)

        = 1200000
```

Answer: `1200000`.

## **2. Java solution**

```

import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;
        long limit = 100000L;

        long first = 0;
        long second = 0;

        for (int num : nums) {
            long abs = Math.abs((long) num);

            if (abs >= first) {
                second = first;
                first = abs;
            } else if (abs > second) {
                second = abs;
            }
        }

        long replaceProduct = limit * first * second;

        long originalProduct = Long.MIN_VALUE;

        if (n >= 4) {
            long option1 = (long) nums[n - 1]
                    * nums[n - 2] * nums[n - 3];

            long option2 = (long) nums[0]
                    * nums[1] * nums[n - 1];

            originalProduct = Math.max(option1, option2);
        }

        return Math.max(replaceProduct, originalProduct);
    }
}

```

## **3. Explanation of the code (How and Why)**

### **Step 1: Sort the array**

```
Arrays.sort(nums);
```

**Why?**

Sorting arranges the elements in ascending order.

Example:

```
Before sorting:
[-4, -2, -1, -3]

After sorting:
[-4, -3, -2, -1]
```

Now:

- `nums[0]` gives the smallest element.
- `nums[n-1]` gives the largest element.

This makes it easier to identify the elements needed for maximum product.

### **Step 2: Initialize variables**

```
int n = nums.length;
long limit = 100000L;

long first = 0;
long second = 0;
```

**Why these variables?**

| Variable | Purpose                            |
| -------- | ---------------------------------- |
| `n`      | Stores array length                |
| `limit`  | Maximum absolute replacement value |
| `first`  | Largest absolute value             |
| `second` | Second-largest absolute value      |

We use `long` because multiplying three large numbers can overflow the `int` range.

### **Step 3: Find the two largest absolute values**

```
for (int num : nums) {
    long abs = Math.abs((long) num);

    if (abs >= first) {
        second = first;
        first = abs;
    } else if (abs > second) {
        second = abs;
    }
}
```

This is the most important part of the solution.

**Why do we need absolute values?**

Consider:

```
nums = [-4, -3, -2, -1]
```

If we select two negative numbers:

```
(-4) * (-3) = 12
```

The result is positive.

Therefore, we cannot simply select the two largest numbers. We need the two numbers with the largest absolute values.

**Dry run:**

| Current number | Absolute value | first | second |
| -------------- | -------------- | ----- | ------ |
| -4             | 4              | 4     | 0      |
| -3             | 3              | 4     | 3      |
| -2             | 2              | 4     | 3      |
| -1             | 1              | 4     | 3      |

At the end:

```
first = 4
second = 3
```

**How does the condition work?**

First condition:

```
if (abs >= first)
```

If the current absolute value is greater than or equal to the largest value, the previous largest becomes the second largest.

```
second = first;
first = abs;
```

Second condition:

```
else if (abs > second)
```

If the current value is not the largest but is greater than the second largest, update `second`.

### **Step 4: Calculate the product after replacement**

```
long replaceProduct = limit * first * second;
```

We can replace one element with either `+100000` or `-100000`.

We choose the sign that makes the product positive.

Example:

```
first = 4
second = 3
limit = 100000

Product = 4 * 3 * 100000

        = 1200000
```

**Why does this work?**

We choose the two original elements with the largest absolute values and use the replacement as the third element.

This maximizes the absolute product involving the replacement.

### **Step 5: Initialize original product**

```
long originalProduct = Long.MIN_VALUE;
```

Why `Long.MIN_VALUE`?

We need to compare the product obtained by replacement with the product of three original elements.

Initially, we use the smallest possible `long` value so that a valid product can replace it.

### **Step 6: Check whether the array has at least four elements**

```
if (n >= 4)
```

Why?

If the array contains only three elements, replacing one element means the selected three elements must include the replacement.

But if the array contains four or more elements, we can replace an element that is not part of our selected three.

For example:

```
nums = [1, 2, 3, 4]
```

We can replace `1` with `100000`, while selecting:

```
2 * 3 * 4 = 24
```

Therefore, we must also consider the original elements.

### **Step 7: Calculate two possible original products**

**Option 1: Three largest elements**

```
long option1 = (long) nums[n - 1]
        * nums[n - 2] * nums[n - 3];
```

Example:

```
[-4, -3, -2, 5, 6]

Three largest = 5, 6, -2

Product = -60
```

**Option 2: Two smallest and one largest**

```
long option2 = (long) nums[0]
        * nums[1] * nums[n - 1];
```

Example:

```
[-10, -9, 2, 3, 4]

Two smallest = -10, -9
Largest = 4

Product = (-10) * (-9) * 4

        = 360
```

Why only these two options?

The maximum product of three elements in a sorted array can be obtained from either:

- The three largest elements.
- The two smallest elements and the largest element.

We compare them:

```
originalProduct = Math.max(option1, option2);
```

### **Step 8: Return the maximum answer**

```
return Math.max(replaceProduct, originalProduct);
```

Finally, compare:

1. Maximum product using the replacement.
2. Maximum product using three original elements, if possible.

Return whichever is larger.

## **4. Complete dry run**

Let's take Example 2:

```
nums = [-4, -2, -1, -3]
```

**Step 1: Sorting**

```
[-4, -3, -2, -1]
```

**Step 2: Find the two largest absolute values**

```
first = 4
second = 3
```

**Step 3: Replacement product**

```
replaceProduct = 100000 * 4 * 3

               = 1200000
```

**Step 4: Original product**

```
option1 = (-1) * (-2) * (-3)
        = -6

option2 = (-4) * (-3) * (-1)
        = -12
```

```
originalProduct = max(-6, -12)
                = -6
```

**Step 5: Final answer**

```
return max(1200000, -6)

Output = 1200000
```

## **5. Complexity analysis**

| Operation                           | Complexity                              |
| ----------------------------------- | --------------------------------------- |
| Sorting                             | \\(O(n \log n)\\)                       |
| Finding two largest absolute values | \\(O(n)\\)                              |
| Calculating products                | \\(O(1)\\)                              |
| Overall time                        | \\(O(n \log n)\\)                       |
| Auxiliary space                     | \\(O(1)\\), excluding sorting internals |

## **6. Important interview revision**

Remember these concepts from this problem:

- `Arrays.sort()` – sorting an array.
- `Math.abs()` – getting the absolute value.
- `Math.max()` – finding the maximum.
- `long` – preventing integer overflow.
- Greedy – selecting the two largest absolute values.

**One important question**

Why do we use `Math.abs((long) num)` instead of simply `Math.abs(num)`?

To avoid the integer overflow edge case for the minimum integer value.

To convert every negative number into a positive number permanently.

Because `Math.abs()` only accepts long values.

Submit



**My recommendation:** Before moving to the next LeetCode problem, try explaining Steps 3, 4, and 7 without looking at the solution. Those are the most important parts of the greedy logic.