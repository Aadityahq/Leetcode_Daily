# **LeetCode 2301. Match Substring After Replacement**



Hard

Java

Sliding Window + Hashing



Let's understand the problem and the corrected solution step by step, including how and why we use each concept.

## **1. Understand the problem**

We are given three inputs:

1. `s` – The main string in which we need to search.
2. `sub` – The pattern that we want to find inside `s`.
3. `mappings` – The replacement rules that allow us to change characters in `sub`.

Our task is to determine whether we can convert `sub` into any substring of `s`.

**Important rules:**

- We can replace characters only in `sub`.
- We can replace a character only according to the given mapping.
- Each character position in `sub` can be replaced at most once.
- We cannot reverse a mapping.
- We can leave characters unchanged.

### **Example**

```
s = "fool3e7bar"
sub = "leet"

mappings = [
    ['e','3'],
    ['t','7'],
    ['t','8']
]
```

We need to find `"leet"` inside `"fool3e7bar"`.

Directly, it doesn't exist.

But we can replace:

```
leet
```

Using the mappings:

```
e → 3
t → 7
```

We get:

```
l3e7
```

Now `"l3e7"` exists inside `s`.

Therefore:

```
Output = true
```

## **2. Approach: Sliding Window + 2D Boolean Array**

We will use two concepts:

1. **2D Boolean Array:** To store which character replacements are allowed.
2. **Sliding Window:** To check every possible substring of `s` having the same length as `sub`.

### **Why do we need a 2D Boolean array?**

Suppose we have:

```
mappings = [
    ['e','3'],
    ['t','7'],
    ['t','8']
]
```

We need an efficient way to check whether a character can be replaced with another character.

We create:

```
boolean[][] map = new boolean[128][128];
```

Here:

```
map['e']['3'] = true;
map['t']['7'] = true;
map['t']['8'] = true;
```

This means:

- `e` can be replaced with `3`.
- `t` can be replaced with `7`.
- `t` can be replaced with `8`.

If a mapping doesn't exist, its value remains `false`.

**Why 128?**

The problem contains uppercase letters, lowercase letters and digits, all of which belong to the ASCII character set. Their character codes fit within an array of size 128.

### **Important: No chaining**

Suppose:

```
a → b
b → c
```

We cannot convert `a` into `c`.

Why?

Because that would require replacing the same position twice:

```
a → b → c
```

The problem allows only one replacement per position.

Therefore, we check only direct mappings.

## **3. Java Code**

```

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        // Step 1: Create a mapping matrix
        boolean[][] map = new boolean[128][128];

        // Step 2: Store the direct replacement mappings
        for (char[] pair : mappings) {
            map[pair[0]][pair[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Step 3: Check every possible window
        for (int i = 0; i <= n - m; i++) {

            boolean matched = true;

            // Step 4: Compare each character
            for (int j = 0; j < m; j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                // If characters are equal, no replacement is needed
                if (a == b) {
                    continue;
                }

                // Check whether direct replacement is possible
                if (!map[a][b]) {
                    matched = false;
                    break;
                }
            }

            // If all characters match, return true
            if (matched) {
                return true;
            }
        }

        return false;
    }
}

```

## **4. Code explanation: Step by step**

### **Step 1: Create a 2D Boolean array**

```
boolean[][] map = new boolean[128][128];
```

We create a 2D array to store replacement possibilities.

Think of it as a table:

| From / To | 3     | 7     | 8     |
| --------- | ----- | ----- | ----- |
| e         | true  | false | false |
| t         | false | true  | true  |

For example:

```
map['e']['3']
```

Returns `true` because the mapping `e → 3` exists.

If we check:

```
map['e']['7']
```

It returns `false` because no such mapping exists.

### **Step 2: Store all mappings**

```
for (char[] pair : mappings) {
    map[pair[0]][pair[1]] = true;
}
```

Let's understand this loop.

Suppose:

```
mappings = {
    {'e', '3'},
    {'t', '7'},
    {'t', '8'}
};
```

In the first iteration:

```
pair[0] = 'e';
pair[1] = '3';
```

So:

```
map['e']['3'] = true;
```

In the second iteration:

```
map['t']['7'] = true;
```

In the third iteration:

```
map['t']['8'] = true;
```

Now all allowed replacements are stored.

**Why do we use a Boolean array instead of a HashMap?**

Because characters have small integer ASCII values. We can directly access a mapping using two array indices in O(1) time.

### **Step 3: Calculate string lengths**

```
int n = s.length();
int m = sub.length();
```

- `n` represents the length of the main string.
- `m` represents the length of the pattern.

We need to check substrings of length `m`.

### **Step 4: Apply Sliding Window**

```
for (int i = 0; i <= n - m; i++)
```

This loop selects every possible starting position of a substring.

Let's understand with an example:

```
s = "fool3e7bar"
sub = "leet"
```

Here:

```
n = 10
m = 4
```

Possible windows:

| i | Window |
| - | ------ |
| 0 | fool   |
| 1 | ool3   |
| 2 | ol3e   |
| 3 | l3e7   |
| 4 | 3e7b   |
| 5 | e7ba   |
| 6 | 7bar   |

Why do we use:

```
i <= n - m
```

Because the last valid starting position is `n - m`.

If we go beyond that position, the substring will exceed the length of `s`.

### **Step 5: Assume the current window matches**

```
boolean matched = true;
```

Initially, we assume the current window can be matched.

If even one character cannot be matched, we change it to `false`.

### **Step 6: Compare individual characters**

```
for (int j = 0; j < m; j++)
```

This loop compares every character of `sub` with the corresponding character in the current window.

```
char a = sub.charAt(j);
char b = s.charAt(i + j);
```

Here:

- `a` is the character from `sub`.
- `b` is the corresponding character from the current window of `s`.

For example:

```
sub    = leet
window = l3e7
```

Let's compare:

**First comparison:**

```
a = 'l';
b = 'l';
```

Both characters are equal.

```
if (a == b) {
    continue;
}
```

We don't need replacement.

**Second comparison:**

```
a = 'e';
b = '3';
```

They are different.

Now we check:

```
if (!map[a][b])
```

Since `map['e']['3']` is `true`, replacement is allowed.

**Third comparison:**

```
a = 'e';
b = 'e';
```

Both are equal, so continue.

**Fourth comparison:**

```
a = 't';
b = '7';
```

Since `map['t']['7']` is `true`, replacement is allowed.

All four characters match.

### **Step 7: Return the answer**

```
if (matched) {
    return true;
}
```

If all characters of the current window match, we immediately return `true`.

If no window matches:

```
return false;
```

## **5. Complete dry run**

**Input**

```
s = "fool3e7bar";
sub = "leet";
```

**Current matching window**

# **l3e7**

**Character comparison**

| Position | `sub` | `s` | Condition      |
| -------- | ----- | --- | -------------- |
| 0        | l     | l   | Equal          |
| 1        | e     | 3   | Mapping exists |
| 2        | e     | e   | Equal          |
| 3        | t     | 7   | Mapping exists |

**All characters matched**

TRUE

# **Output: true**

## **6. Complexity analysis**

Let:

- `n` = length of `s`.
- `m` = length of `sub`.
- `k` = number of mappings.

| Operation            | Time complexity |
| -------------------- | --------------- |
| Create mapping array | O(128²)         |
| Store mappings       | O(k)            |
| Check all windows    | O((n-m+1) × m)  |

**Overall Time Complexity:**

\\[ O(128^2+k+(n-m+1)m) \\]

Since 128 is constant:

\\[ \boxed{O(k+n\times m)} \\]

**Space Complexity:**

\\[ \boxed{O(128^2)=O(1)} \\]

## **7. Important things to remember for interviews**

| Concept          | Why we use it                                  |
| ---------------- | ---------------------------------------------- |
| 2D Boolean array | Stores direct character replacement rules      |
| Sliding Window   | Checks every possible substring                |
| Nested loop      | Compares each character                        |
| `continue`       | Skips characters that are already equal        |
| `break`          | Stops checking a window when a mismatch occurs |
| `matched`        | Tracks whether the current window is valid     |

### **Test your understanding**

**Q1. Why do we use a 2D Boolean array?**

To sort the characters

To check direct replacement in O(1)

To find duplicate characters

**Q2. If mappings contain a → b and b → c, can we convert a into c?**

Yes, using two replacements

No, because each position can be replaced only once

Only if c appears in s

**Q3. Why do we use i <= n - m?**

To check all valid windows without going out of bounds

To skip the first character

To reverse the string

Check answers

**The main takeaway:** We are not actually modifying `sub`. We are checking whether each character in a possible window of `s` is either already equal to the corresponding character in `sub` or can be directly obtained using the given mapping.