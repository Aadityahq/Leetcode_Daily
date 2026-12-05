
# **LeetCode 3561 – Resulting String After Adjacent Removals**



Medium

Stack

String



## **1. Understanding the problem**

You are given a string `s` containing lowercase English letters.

You need to repeatedly remove the **leftmost pair of adjacent characters** that are consecutive in the alphabet.

Two characters are consecutive if:

- Their difference is `1` (like `a, b` or `b, a`).
- They are `a` and `z` because the alphabet is circular.

After removing a pair, the remaining characters shift together.

Continue until no valid adjacent pair exists. Return the final string.

### **Examples**

**Example 1:**

```
Input:  s = "abc"

Step 1: "abc"
        Remove "ab"

Step 2: "c"

Output: "c"
```

**Example 2:**

```
Input:  s = "adcb"

Step 1: "adcb"
        Remove "dc"

Step 2: "ab"
        Remove "ab"

Step 3: ""

Output: ""
```

**Example 3:**

```
Input:  s = "zadb"

Step 1: "zadb"
        Remove "za"

Step 2: "db"

Output: "db"
```

## **2. Java Solution – Using Stack**

The most efficient approach is to use a **Stack (LIFO)**.

```

class Solution {
    public String resultingString(String s) {

        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {

            int n = stack.length();

            if (n > 0) {

                char last = stack.charAt(n - 1);

                int diff = Math.abs(ch - last);

                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(n - 1);
                    continue;
                }
            }

            stack.append(ch);
        }

        return stack.toString();
    }
}

```

## **3. Explanation – How and Why?**

Let's understand why we use a stack.

### **Step 1: Why Stack?**

Think about this:

Whenever we encounter a new character, we only need to check whether it forms a valid pair with the **last character we have kept**.

If they form a valid pair:

- Remove the previous character.
- Do not add the current character.

Otherwise:

\- Add the current character to the stack.

This is exactly how a stack works.

We use `StringBuilder` instead of Java's `Stack` class because it provides efficient append and last-character deletion operations.

### **Step 2: Check consecutive characters**

```
int diff = Math.abs(ch - last);
```

We calculate the ASCII difference between the current character and the last character.

For example:

| Characters | Difference | Consecutive? |
| ---------- | ---------- | ------------ |
| a, b       | 1          | Yes          |
| b, a       | 1          | Yes          |
| c, d       | 1          | Yes          |
| z, a       | 25         | Yes          |
| a, z       | 25         | Yes          |
| a, c       | 2          | No           |

Therefore:

```
if (diff == 1 || diff == 25)
```

We check both conditions because the alphabet is circular.

### **Step 3: Remove or add characters**

```
if (diff == 1 || diff == 25) {
    stack.deleteCharAt(n - 1);
    continue;
}
```

If the characters are consecutive, remove the last character from our stack.

We also skip adding the current character using `continue`.

Otherwise:

```
stack.append(ch);
```

Add the current character to the stack.

## **4. Dry Run**

Let's take:

```
s = "adcb"
```

Initially:

```
stack = ""
```

**Iteration 1**

Add

Current character = `a`

Stack is empty, so add `a`.

# **a**

**Iteration 2**

Add

Current character = `d`

Compare `d` and `a`.

Difference = 3, so add `d`.

# **ad**

**Iteration 3**

Remove

Current character = `c`

Compare `c` and `d`.

Difference = 1, so remove `d` and skip `c`.

# **a**

**Iteration 4**

Remove

Current character = `b`

Compare `b` and `a`.

Difference = 1, so remove `a` and skip `b`.

# **""**

Final Answer:

```
""
```

## **5. Complexity Analysis**

Let `n` be the length of the input string.

| Complexity | Value | Reason                                      |
| ---------- | ----- | ------------------------------------------- |
| Time       | O(n)  | We traverse the string once.                |
| Space      | O(n)  | StringBuilder can store up to n characters. |

**Why O(n) time?**

- Each character is processed exactly once.
- Each character is appended at most once.
- Each character can be removed at most once.

Therefore, total time complexity is **O(n)**.

## **6. Important Concept to Remember**

This problem teaches an important DSA pattern:

**Stack + Adjacent Element Cancellation**

Whenever a problem involves:

- Removing adjacent pairs.
- Comparing the current element with the previous remaining element.
- Repeatedly removing elements until no more operations are possible.

Think about using a Stack.

The important trick is that after removing a pair, the newly adjacent characters might also form a valid pair. The stack automatically handles this because the next character is compared with the new top.

Key takeaway

Instead of repeatedly modifying the original string and checking all adjacent pairs, process characters once using a stack. This reduces a potentially quadratic solution to O(n).