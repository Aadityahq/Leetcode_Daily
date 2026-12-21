# **2060. Check if an Original String Exists Given Two Encoded Strings**

**Difficulty:** Hard\
**Topics:** String, Dynamic Programming, DFS, Memoization, Backtracking\
**Problem:** [LeetCode 2060](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/?utm_source=chatgpt.com)

## **1. Understanding the problem**

We are given two encoded strings, `s1` and `s2`. We need to determine whether both strings can represent the same original string.

In an encoded string:

- Letters represent actual characters of the original string.
- Numbers represent the number of unknown characters.
- Consecutive digits can be interpreted in multiple ways.

For example:

```
s1 = "a3b"
```

Here, `3` represents any three lowercase English characters.

```
a _ _ _ b
```

Possible original strings are `axyzb`, `aaaab`, `apqrb`, etc.

Now, suppose:

```
s1 = "a3b"
s2 = "ax2b"
```

s1

## **a**

## **?**

## **?**

## **?**

## **b**

s2

## **a**

## **x**

## **?**

## **?**

## **b**

Original

## **a**

## **x**

## **y**

## **z**

## **b**

Both encoded strings can represent "axyzb". Therefore, the answer is true.

## **2. Why is this problem difficult?**

The main difficulty is that consecutive digits can be divided into different numbers.

Consider:

```
s1 = "l123e"
```

The number `123` can be interpreted in four different ways.

| Interpretation | Unknown characters | Total string length |
| -------------- | ------------------ | ------------------- |
| 123            | 123                | 125                 |
| 1 + 23         | 24                 | 26                  |
| 12 + 3         | 15                 | 17                  |
| 1 + 2 + 3      | 6                  | 8                   |

Similarly:

```
s2 = "44"
```

It can represent either 44 unknown characters or `4 + 4 = 8` unknown characters.

Both strings can represent an original string of length 8, such as `leetcode`.

Therefore, we cannot simply convert consecutive digits into a single number. We must explore all possible interpretations.

## **3. Optimal approach — DFS + Memoization**

Instead of generating every possible original string, we maintain three variables:

| Variable | Purpose                                                        |
| -------- | -------------------------------------------------------------- |
| `i`      | Current index in `s1`                                          |
| `j`      | Current index in `s2`                                          |
| `diff`   | Difference between the decoded prefix lengths of `s1` and `s2` |

Our recursive function will be:

```
dfs(i, j, diff)
```

The most important variable is `diff`.

**Case 1: diff = 0**

Both decoded prefixes are aligned. The next actual letters must match.

**Case 2: diff = 2**

s1 is ahead by two unknown characters. We need to consume characters from s2.

**Case 3: diff = -2**

s2 is ahead by two unknown characters. We need to consume characters from s1.

## **4. Java solution**

```
class Solution {

    private String s1, s2;
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        memo = new Boolean[s1.length() + 1]
                          [s2.length() + 1][2001];

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {

        // Base case
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int index = diff + 1000;

        // Return previously calculated result
        if (memo[i][j][index] != null) {
            return memo[i][j][index];
        }

        // Case 1: Process digits in s1
        if (diff <= 0) {
            int num = 0;

            for (int k = i; k < s1.length()
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(k + 1, j, diff + num)) {
                    return memo[i][j][index] = true;
                }
            }
        }

        // Case 2: Process digits in s2
        if (diff >= 0) {
            int num = 0;

            for (int k = j; k < s2.length()
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(i, k + 1, diff - num)) {
                    return memo[i][j][index] = true;
                }
            }
        }

        // Case 3: s1 needs to catch up
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(i + 1, j, diff + 1)) {
                return memo[i][j][index] = true;
            }
        }

        // Case 4: s2 needs to catch up
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(i, j + 1, diff - 1)) {
                return memo[i][j][index] = true;
            }
        }

        // Case 5: Both strings are aligned
        if (diff == 0 && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(i + 1, j + 1, 0)) {
                return memo[i][j][index] = true;
            }
        }

        return memo[i][j][index] = false;
    }
}
```

## **5. Code explanation — How and Why**

### **Step 1: Initialize memoization**

```
memo = new Boolean[s1.length() + 1]
                  [s2.length() + 1][2001];

return dfs(0, 0, 0);
```

Initially, both pointers are at index `0`, and neither string is ahead of the other.

**Why a three-dimensional array?**

Because every recursive state depends on three variables: `i`, `j` and `diff`.

**Why 2001?**

A consecutive digit sequence contains at most three digits. Therefore, the maximum number we can parse at once is `999`.

By processing numbers only from the string that is not ahead, we keep `diff` within the range `-999` to `999`.

Since Java does not support negative array indices, we use an offset:

```
int index = diff + 1000;
```

| diff | Array index |
| ---- | ----------- |
| -999 | 1           |
| -5   | 995         |
| 0    | 1000        |
| 5    | 1005        |
| 999  | 1999        |

We use `Boolean` instead of `boolean` because we need three possible states: `null` (not calculated), `true` and `false`.

### **Step 2: Base condition**

```
if (i == s1.length() && j == s2.length()) {
    return diff == 0;
}
```

When both strings are completely processed, their decoded lengths must be equal.

If `diff` is not zero, one string still has unmatched characters.

### **Step 3: Process digits in s1**

```
if (diff <= 0) {
    int num = 0;

    for (int k = i; k < s1.length()
            && Character.isDigit(s1.charAt(k)); k++) {

        num = num * 10 + (s1.charAt(k) - '0');

        if (dfs(k + 1, j, diff + num)) {
            return memo[i][j][index] = true;
        }
    }
}
```

Suppose the current digits are `"123"`.

The loop generates:

The remaining digits are explored through subsequent recursive calls.

**Why add&#x20;**`num`**&#x20;to&#x20;**`diff`**?**

Because the decoded length of `s1` increases by `num` unknown characters.

**Why only when&#x20;**`diff <= 0`**?**

Because `s1` is either behind `s2` or aligned with it. If `s1` is already ahead, we can process `s2` first without losing any valid interpretation.

### **Step 4: Process digits in s2**

```
if (diff >= 0) {
    int num = 0;

    for (int k = j; k < s2.length()
            && Character.isDigit(s2.charAt(k)); k++) {

        num = num * 10 + (s2.charAt(k) - '0');

        if (dfs(i, k + 1, diff - num)) {
            return memo[i][j][index] = true;
        }
    }
}
```

This is similar to the previous step.

However, we subtract `num` because `diff` represents:

```
diff = decoded length of s1 - decoded length of s2
```

Increasing the decoded length of `s2` decreases `diff`.

### **Step 5: Consume a letter from s1**

```
if (diff < 0 && i < s1.length()
        && Character.isLetter(s1.charAt(i))) {

    if (dfs(i + 1, j, diff + 1)) {
        return memo[i][j][index] = true;
    }
}
```

When `diff` is negative, `s2` has unmatched unknown characters.

An actual letter from `s1` can match one of those unknown characters.

Therefore:

```
i = i + 1
diff = diff + 1
```

### **Step 6: Consume a letter from s2**

```
if (diff > 0 && j < s2.length()
        && Character.isLetter(s2.charAt(j))) {

    if (dfs(i, j + 1, diff - 1)) {
        return memo[i][j][index] = true;
    }
}
```

When `diff` is positive, `s1` has unmatched unknown characters.

A letter from `s2` can match one of those characters.

Therefore:

```
j = j + 1
diff = diff - 1
```

### **Step 7: Match actual characters**

```
if (diff == 0 && i < s1.length()
        && j < s2.length()
        && Character.isLetter(s1.charAt(i))
        && s1.charAt(i) == s2.charAt(j)) {

    if (dfs(i + 1, j + 1, 0)) {
        return memo[i][j][index] = true;
    }
}
```

When `diff == 0`, both strings are aligned.

If both current characters are letters, they must be identical. Otherwise, this matching path is invalid.

## **6. Dry run**

### **Example 1**

```
s1 = "l123e"
s2 = "44"
```

We will follow one successful recursive path.

Interactive dry run

Step 1 of 8

**s1**

## **l**

0

## **1**

1

## **2**

2

## **3**

3

## **e**

4

**s2**

## **4**

0

## **4**

1

i

# **0**

j

# **0**

diff

# **0**

Start with both pointers at index 0.

&#x20;Previous ResetNext&#x20;

The recursive calls are:

| Operation               | i | j | diff |
| ----------------------- | - | - | ---- |
| Initial state           | 0 | 0 | 0    |
| Read first `4` from s2  | 0 | 1 | -4   |
| Consume `l`             | 1 | 1 | -3   |
| Read `1` from s1        | 2 | 1 | -2   |
| Read `2` from s1        | 3 | 1 | 0    |
| Read `3` from s1        | 4 | 1 | 3    |
| Read second `4` from s2 | 4 | 2 | -1   |
| Consume `e`             | 5 | 2 | 0    |

Both strings are completely processed and `diff == 0`.

```
Output: true
```

### **Example 2**

```
s1 = "a5b"
s2 = "c5b"
```

Initially:

```
i = 0
j = 0
diff = 0
```

Both current characters are letters.

```
s1[0] = 'a'
s2[0] = 'c'

'a' != 'c'
```

Neither string starts with an unknown character, so the mismatch cannot be resolved.

```
Output: false
```

## **7. Why do we use memoization?**

Without memoization, DFS may calculate the same state multiple times through different interpretations of digits.

```
if (memo[i][j][index] != null) {
    return memo[i][j][index];
}
```

Once a state is calculated, we store its result and reuse it whenever the same state appears again.

This avoids redundant recursive calls and reduces exponential exploration to a bounded number of states.

## **8. Why does this approach work?**

Every possible valid encoding consists of actual letters and groups of unknown characters.

Our algorithm explores every possible numeric partition, matches actual letters with unknown characters whenever possible, and directly compares actual letters when both strings are aligned.

Since every recursive call advances at least one pointer, the recursion always terminates.

If any valid interpretation reaches the end of both strings with no unmatched characters, we return `true`. Otherwise, after exploring all possibilities, we return `false`.

## **9. Complexity analysis**

Let:

- `n` = length of `s1`
- `m` = length of `s2`
- `D` = number of possible difference states, bounded by approximately 2000.

| Complexity       | Value        |
| ---------------- | ------------ |
| Time complexity  | O(n × m × D) |
| Space complexity | O(n × m × D) |
| Recursion stack  | O(n + m)     |

Each state explores at most three consecutive digits and a constant number of character-matching operations.

Since `D` is bounded by a constant under the given constraints, the time and space complexities can also be expressed as **O(n × m)**.

## **10. Key takeaways**

- Use DFS when multiple interpretations of an input are possible.
- Use memoization when recursive states can repeat.
- Track the difference between decoded lengths instead of constructing actual strings.
- Use an offset to store negative DP states in an array.
- When two decoded prefixes are aligned, their actual letters must match.

**Core intuition:** Instead of finding the original string, we determine whether an original string can exist by tracking and resolving unmatched characters.

*Implementation note: I chose top-down dynamic programming with a three-dimensional memoization array for easier understanding. The solution has been reasoned through but has not been executed against the LeetCode judge here.*