# **LeetCode 2295 – Replace Elements in an Array**



Medium

HashMap

Array



## **1. Understanding the problem**

You are given two things:

1. **nums:** An array containing distinct positive integers.
2. **operations:** A 2D array containing replacement operations.

Each operation has two values:

- `operations[i][0]` → Number that needs to be replaced.
- `operations[i][1]` → New number that replaces it.

You must perform all operations in the given order and return the final array.

**Important:** We are replacing values, not array indices.

### **Example**

```
nums = [1, 2, 4, 6]

operations = [
    [1, 3],
    [4, 7],
    [6, 1]
]
```

Let's perform the operations one by one.

**Initial array**

# **1**

# **2**

# **4**

# **6**

**Operation 1: Replace 1 with 3**

1

3

# **3**

# **2**

# **4**

# **6**

**Operation 2: Replace 4 with 7**

4

7

# **3**

# **2**

# **7**

# **6**

**Operation 3: Replace 6 with 1**

6

1

# **3**

# **2**

# **7**

# **1**

Final Answer: [3, 2, 7, 1]

## **2. Java Solution – Using HashMap**

This problem can be solved efficiently using a `HashMap`.

### **Code**

```

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store number and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Perform all replacement operations
        for (int[] op : operations) {

            int oldValue = op[0];
            int newValue = op[1];

            int index = map.get(oldValue);

            nums[index] = newValue;

            map.remove(oldValue);
            map.put(newValue, index);
        }

        return nums;
    }
}

```

## **3. Explanation – How and Why?**

Let's understand the logic step by step.

### **Step 1: Create a HashMap**

```
HashMap<Integer, Integer> map = new HashMap<>();
```

Why do we need a HashMap?

Suppose we have:

```
nums = [1, 2, 4, 6]
```

We need to find the index of a number whenever an operation asks us to replace it.

If we use a normal array search, we may need to traverse the entire array for every operation.

Instead, we store each number with its index in a HashMap.

### **Step 2: Store values and their indices**

```
for (int i = 0; i < nums.length; i++) {
    map.put(nums[i], i);
}
```

Our HashMap will look like this:

| Key (Number) | Value (Index) |
| ------------ | ------------- |
| 1            | 0             |
| 2            | 1             |
| 4            | 2             |
| 6            | 3             |

**Why this approach?**

Because `map.get(number)` gives us its index in approximately O(1) time.

### **Step 3: Traverse operations**

```
for (int[] op : operations) {
    int oldValue = op[0];
    int newValue = op[1];
}
```

Each operation contains two elements.

For example:

```
op = [1, 3]

oldValue = 1
newValue = 3
```

We need to replace `1` with `3`.

### **Step 4: Find the index of oldValue**

```
int index = map.get(oldValue);
```

For the first operation:

```
oldValue = 1

map.get(1) = 0
```

So, the number `1` is present at index `0`.

### **Step 5: Update the original array**

```
nums[index] = newValue;
```

Now:

```
nums = [3, 2, 4, 6]
```

We have successfully replaced `1` with `3`.

### **Step 6: Update the HashMap**

```
map.remove(oldValue);
map.put(newValue, index);
```

This is very important!

Before replacement:

```
1 → 0
```

After replacement:

```
3 → 0
```

We remove the old mapping and insert the new mapping.

**Why?**

Because future operations may refer to the newly replaced number.

For example:

```
operations = [[1,3], [3,5]]
```

After the first operation, the number `1` no longer exists. The number `3` is now at index `0`.

So, our HashMap must also be updated.

## **4. Dry Run**

Let's dry-run the complete example.

Initial:

```
nums = [1, 2, 4, 6]

map = {
    1=0,
    2=1,
    4=2,
    6=3
}
```

| Operation | Index | Updated Array |
| --------- | ----- | ------------- |
| [1, 3]    | 0     | [3, 2, 4, 6]  |
| [4, 7]    | 2     | [3, 2, 7, 6]  |
| [6, 1]    | 3     | [3, 2, 7, 1]  |

Final result:

```
[3, 2, 7, 1]
```

## **5. Complexity Analysis**

Let:

- `n` = length of nums.
- `m` = number of operations.

| Operation             | Time Complexity |
| --------------------- | --------------- |
| Creating HashMap      | O(n)            |
| Processing operations | O(m)            |
| Returning array       | O(1)            |

**Overall Time Complexity:**

\\[ \boxed{O(n+m)} \\]

**Space Complexity:**

\\[ \boxed{O(n)} \\]

We store `n` elements in the HashMap.

## **6. Important Interview Concepts**

Remember these points:

1. **Why HashMap?** To find the index of a number in approximately O(1) time.
2. **Why store index instead of value?** Because we need to update the original array at the correct position.
3. **Why remove oldValue?** Because that number no longer exists in the array.
4. **Why insert newValue?** Because future operations may need to locate the newly replaced number.
5. **Why not use nested loops?** Nested loops could take O(n × m), which is too slow for constraints of \\(10^5\\).

**Remember this pattern**

# **HashMap: Value → Index**

Whenever an array problem asks you to repeatedly find an element and update its position, consider using a HashMap to optimize searching.

**My interview tip:** The most important part of this problem is not just updating `nums[index]`. It is keeping the HashMap synchronized with the updated array. That's the key idea behind the entire solution.