# **LeetCode 3884. First Matching Character From Both Ends**



Easy

String

Two Pointers



## **1. Problem Explanation**

We are given a string `s` containing lowercase English letters.

We need to find the **smallest index&#x20;**`i` where the character from the beginning and the character from the corresponding position at the end are equal.

The comparison is:

```
s[i] == s[n - i - 1]
```

Where:

- `i` is the current index from the beginning.
- `n` is the length of the string.
- `n - i - 1` is the corresponding index from the end.

If we don't find any matching characters, return `-1`.

**Important:** We start checking from index `0` and move forward. The first match is our answer.

## **2. Java Solution**

```

class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}

```

## **3. Code Explanation – How and Why?**

Let's understand each part.

**Step 1: Calculate the string length**

```
int n = s.length();
```

We store the length because we need it to calculate the corresponding index from the end.

**Step 2: Iterate through the string**

```
for (int i = 0; i < n; i++)
```

We start from index `0` and check every index in increasing order.

Why?

Because the problem asks for the smallest matching index. Moving from left to right guarantees that the first match is the smallest one.

**Step 3: Compare characters from both ends**

```
if (s.charAt(i) == s.charAt(n - i - 1))
```

Here:

- `s.charAt(i)` gets the character from the beginning.
- `s.charAt(n - i - 1)` gets the corresponding character from the end.

If both characters are equal, we immediately return `i`.

**Step 4: Return -1**

```
return -1;
```

If the loop completes without finding a match, it means no valid index exists.

Therefore, we return `-1`.

## **4. Dry Run**

Let's take Example 1:

```
s = "abcacbd"
```

String indices:

**a**

0

**b**

1

**c**

2

**a**

3

**c**

4

**b**

5

**d**

6

Match at index 1

The characters at indices 1 and 5 are both 'b'.

| `i` | `n-i-1` | Comparison | Result |
| --- | ------- | ---------- | ------ |
| 0   | 6       | `a == d`   | False  |
| 1   | 5       | `b == b`   | True   |

At index `1`, we find a match.

So we immediately return:

```
return 1;
```

**Output:&#x20;**`1`

### **Example 2**

```
s = "abc"
```

| `i` | `n-i-1` | Comparison       |
| --- | ------- | ---------------- |
| 0   | 2       | `a == c` → False |
| 1   | 1       | `b == b` → True  |

Output: `1`

Notice that when `i = 1`, both positions are the same. A character always matches itself.

### **Example 3**

```
s = "abcdab"
```

| `i` | `n-i-1` | Comparison       |
| --- | ------- | ---------------- |
| 0   | 5       | `a == b` → False |
| 1   | 4       | `b == a` → False |
| 2   | 3       | `c == d` → False |
| 3   | 2       | `d == c` → False |
| 4   | 1       | `a == b` → False |
| 5   | 0       | `b == a` → False |

No matching characters are found.

Output: `-1`

## **5. Complexity Analysis**

Let `n` be the length of the string.

| Complexity | Value | Reason                                       |
| ---------- | ----- | -------------------------------------------- |
| Time       | O(n)  | In the worst case, we check every character. |
| Space      | O(1)  | We only use one integer variable.            |

The solution is efficient because we don't create another string or use any additional data structure.

## **6. Important Interview Concept**

The main thing to understand is this formula:

```
n - i - 1
```

Why do we subtract `1`?

Because string indexing starts from `0`, not `1`.

For example, if the length is `7`:

| Index from start (`i`) | Index from end (`n-i-1`) |
| ---------------------- | ------------------------ |
| 0                      | 6                        |
| 1                      | 5                        |
| 2                      | 4                        |
| 3                      | 3                        |

This is called **mirror indexing**.

Also, notice that we don't actually need two pointers here. A single loop with a calculated index is enough.

**Key takeaway:** Whenever a problem asks you to compare corresponding characters from the beginning and end of a string, think about the mirror index formula:

\\[ \boxed{n-i-1} \\]

Understanding this formula will help you solve many string-based problems.