# 2053. Kth Distinct String in an Array

**Difficulty:** Easy  
**Topics:** Array, Hash Table, String, Counting  
**Problem:** [LeetCode 2053](https://leetcode.com/problems/kth-distinct-string-in-an-array/)

## 1. Understanding the Problem

You are given two inputs.

- An array of strings `arr`.
- An integer `k`.

Your task is to find the **kth distinct string** in the array while maintaining its original order.

### What is a distinct string?

A string is considered distinct if it appears **exactly once** in the entire array.

If there are fewer than `k` distinct strings, return an empty string `""`.

### Example

```text
Input: arr = ["d","b","c","b","c","a"], k = 2
Output: "a"
```

Let's count the occurrences of each string.

| String | Frequency | Distinct |
|---|---:|---|
| d | 1 | ✅ Yes |
| b | 2 | ❌ No |
| c | 2 | ❌ No |
| a | 1 | ✅ Yes |

The distinct strings in their original order are `["d", "a"]`.

- 1st distinct string → `"d"`
- 2nd distinct string → `"a"`

Since `k = 2`, we return `"a"`.

---

## 2. Approach — HashMap (Optimal Solution)

### Intuition

We need to solve two things.

1. How many times does each string appear?
2. Which distinct string appears at the kth position?

We can use a `HashMap` to store the frequency of every string.

Then, we traverse the original array again to find the kth string whose frequency is exactly `1`.

### Why use a HashMap?

- It stores data in key-value pairs.
- It allows efficient frequency counting.
- It provides average O(1) insertion and lookup for these bounded-length strings.
- It eliminates the need for nested loops.

---

## 3. Java Solution

```java
import java.util.HashMap;

class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        // Step 1: Count the frequency of each string
        for (String str : arr) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        // Step 2: Find the kth distinct string
        for (String str : arr) {
            if (map.get(str) == 1) {
                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        // Step 3: Fewer than k distinct strings
        return "";
    }
}
```

---

## 4. Step-by-Step Code Explanation

### Step 1 — Create a HashMap

```java
HashMap<String, Integer> map = new HashMap<>();
```

We create a HashMap where each entry contains the following.

- **Key (`String`)** — The string from the array.
- **Value (`Integer`)** — The number of times that string appears.

Initially, the map is empty.

```text
map = {}
```

### Step 2 — Count the frequency of each string

```java
for (String str : arr) {
    map.put(str, map.getOrDefault(str, 0) + 1);
}
```

We traverse the entire array and count the occurrences of every string.

#### How does `getOrDefault()` work?

```java
map.getOrDefault(str, 0)
```

- If the string already exists, it returns its current frequency.
- If the string doesn't exist, it returns the default value `0`.

We then add `1` and update the frequency.

For example, when `"b"` appears for the first time,

```java
map.put("b", 0 + 1);
```

When `"b"` appears for the second time,

```java
map.put("b", 1 + 1);
```

The final frequency of `"b"` becomes `2`.

### Step 3 — Traverse the original array again

```java
for (String str : arr) {
```

We iterate through the original array again to maintain the order of strings.

**Why don't we iterate directly over the HashMap?**

A regular Java `HashMap` does not guarantee insertion order. The problem specifically requires the original order of appearance.

### Step 4 — Check whether the string is distinct

```java
if (map.get(str) == 1) {
```

If the frequency of the current string is exactly `1`, it is distinct.

Otherwise, we skip it.

### Step 5 — Decrease k

```java
k--;
```

Whenever we encounter a distinct string, we decrease `k` by `1`.

**Why do we decrement k?**

It represents how many more distinct strings we need to encounter before reaching our answer.

For example, if `k = 2`,

| Distinct string found | Value of k |
|---|---:|
| Initially | 2 |
| First distinct string | 1 |
| Second distinct string | 0 |

When `k` becomes `0`, we have found our answer.

### Step 6 — Return the answer

```java
if (k == 0) {
    return str;
}
```

We immediately return the current string because it is the kth distinct string.

### Step 7 — Return an empty string

```java
return "";
```

If we finish traversing the array and `k` never reaches `0`, there are fewer than `k` distinct strings.

---

## 5. Dry Run

### Input

```text
arr = ["d","b","c","b","c","a"]
k = 2
```

### First Pass — Build the Frequency Map

| Index | Current String | HashMap after insertion |
|---:|---|---|
| 0 | d | `{d=1}` |
| 1 | b | `{d=1, b=1}` |
| 2 | c | `{d=1, b=1, c=1}` |
| 3 | b | `{d=1, b=2, c=1}` |
| 4 | c | `{d=1, b=2, c=2}` |
| 5 | a | `{d=1, b=2, c=2, a=1}` |

Final HashMap contents:

```text
{
    d = 1,
    b = 2,
    c = 2,
    a = 1
}
```

### Second Pass — Find the kth Distinct String

Initially, `k = 2`.

| Index | String | Frequency | Distinct? | k Before | k After | Action |
|---:|---|---:|---|---:|---:|---|
| 0 | d | 1 | ✅ | 2 | 1 | Continue |
| 1 | b | 2 | ❌ | 1 | 1 | Skip |
| 2 | c | 2 | ❌ | 1 | 1 | Skip |
| 3 | b | 2 | ❌ | 1 | 1 | Skip |
| 4 | c | 2 | ❌ | 1 | 1 | Skip |
| 5 | a | 1 | ✅ | 1 | 0 | Return `"a"` |

### Final Output

```text
"a"
```

---

## 6. How and Why This Solution Works

### Why do we need two traversals?

Consider the following example.

```text
arr = ["a", "b", "a"]
k = 1
```

During the first traversal, when we encounter `"a"` for the first time, we cannot determine whether it is distinct because it might appear again later.

And in this case, it does.

Therefore,

- **First traversal** determines the actual frequency of every string.
- **Second traversal** identifies distinct strings in their original order.

### Why is the solution correct?

The first traversal guarantees that the HashMap contains the exact frequency of every string.

The second traversal guarantees that:

- Only strings with frequency `1` are considered.
- The original order is preserved.
- `k` decreases exactly once for every distinct string encountered.

Therefore, when `k` reaches `0`, the current string must be the kth distinct string.

---

## 7. Time and Space Complexity

Let `n` be the length of the array.

### Time Complexity — O(n)

| Operation | Complexity |
|---|---|
| Building the HashMap | O(n) |
| Finding the kth distinct string | O(n) |
| Total | O(2n) = O(n) |

Both loops run independently, so their complexities are added.

This is the average-case complexity, given that each string has at most five characters.

### Space Complexity — O(n)

In the worst case, every string is different, so the HashMap stores `n` entries.

| Complexity | Result |
|---|---|
| **Time Complexity** | **O(n)** |
| **Space Complexity** | **O(n)** |

---

## 8. Edge Cases

| Input | k | Output | Reason |
|---|---:|---|---|
| `["a"]` | 1 | `"a"` | Single distinct string |
| `["a","a"]` | 1 | `""` | No distinct strings |
| `["a","b","c"]` | 2 | `"b"` | All strings are distinct |
| `["a","b","a"]` | 3 | `""` | Insufficient distinct strings |
| `["a","a","b","c"]` | 1 | `"b"` | First distinct string |
| `["aaa","aa","a"]` | 1 | `"aaa"` | Original order is maintained |

---

## 9. Key Takeaways

- Use a **HashMap** for frequency counting.
- Use `getOrDefault()` to simplify frequency updates.
- Traverse the original array whenever order matters.
- Decrement `k` whenever a valid element is found.
- Return immediately when `k == 0`.

**DSA Pattern:** Frequency Counting + Two-Pass Traversal.

This pattern is also useful for problems such as First Unique Character in a String, Find Lucky Integer in an Array, and Sum of Unique Elements.