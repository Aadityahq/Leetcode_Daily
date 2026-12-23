# **2262. Total Appeal of A String**

Hard

String · Dynamic Programming · Counting · Hashing

[View Problem on LeetCode](https://leetcode.com/problems/total-appeal-of-a-string/?utm_source=chatgpt.com)

## **1. Problem explanation**

You are given a string `s` consisting of lowercase English letters.

The **appeal of a string** is the number of distinct characters present in that string.

For example:

- `"abb"` → Appeal = 2 (`a`, `b`)
- `"abc"` → Appeal = 3 (`a`, `b`, `c`)
- `"aaa"` → Appeal = 1 (`a`)

You need to calculate the sum of the appeals of **all possible non-empty substrings** of `s`.

### **Example 1**

```
Input: s = "abbca"
Output: 28
```

| Length    | Substrings        | Total appeal |
| --------- | ----------------- | ------------ |
| 1         | a, b, b, c, a     | 5            |
| 2         | ab, bb, bc, ca    | 7            |
| 3         | abb, bbc, bca     | 7            |
| 4         | abbc, bbca        | 6            |
| 5         | abbca             | 3            |
| **Total** | **15 substrings** | **28**       |

### **Example 2**

```
Input: s = "code"
Output: 20
```

Since every character is distinct, the appeal of each substring is equal to its length.

### **Constraints**

- `1 <= s.length <= 100000`
- `s` consists of lowercase English letters.

## **2. Brute force approach**

The simplest approach is to generate every possible substring, count its distinct characters using a HashSet, and add its appeal to the answer.

Even if we maintain a HashSet while extending each substring, the time complexity will be **O(n²)**.

Since the string can contain 100,000 characters, this approach will result in Time Limit Exceeded (TLE).

We need a more efficient approach.

## **3. Optimal approach — Last occurrence + contribution counting**

Instead of generating every substring, we calculate the total appeal of all substrings ending at each index.

We maintain three variables:

- `lastSeen[26]`: Stores the last occurrence index of every character, initially `-1`.
- `currentAppeal`: Total appeal of all substrings ending at the current index.
- `totalAppeal`: Total appeal of all substrings processed so far.

### **Key observation**

When we encounter a character at index `i`, and its previous occurrence was at index `prev`, the number of substrings ending at `i` in which this character contributes a new distinct character is:

\\[ i-prev \\]

Therefore:

\\[ currentAppeal = currentAppeal + (i-prev) \\]

\\[ totalAppeal = totalAppeal + currentAppeal \\]

If the character has never appeared before, its previous index is `-1`.

## **4. Java solution**

```
import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long currentAppeal = 0;
        long totalAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';

            currentAppeal += i - lastSeen[ch];

            totalAppeal += currentAppeal;

            lastSeen[ch] = i;
        }

        return totalAppeal;
    }
}
```

## **5. How and why it works**

Consider the string `"abbca"`.

Suppose we are processing the second occurrence of `'b'` at index 2.

| Substring ending at index 2 | New distinct character? |
| --------------------------- | ----------------------- |
| `"abb"`                     | No — b already exists   |
| `"bb"`                      | No — b already exists   |
| `"b"`                       | Yes — new contribution  |

Only one substring receives a new contribution from the current `'b'`.

```
Current index = 2
Previous index = 1

New contribution = 2 - 1 = 1
```

All substrings starting at or before the previous occurrence already contain `'b'`. Therefore, adding another `'b'` does not increase their appeal.

Only substrings starting after the previous occurrence receive an additional appeal of 1.

This is exactly why we use `i - lastSeen[ch]`.

## **6. Step-by-step dry run**

**Input:** `s = "abbca"`

Interactive dry runStep 1 of 5

0aCurrent1b 2b 3c 4a&#x20;

New contribution

\\[ i-prev=0-(-1)=1 \\]

\\[ currentAppeal=0+1=1 \\]

Current appeal

# **1**

Total appeal

# **1**

**Substrings ending at index 0**

"a"

New contribution +1

1

Last occurrence array (relevant characters)

a

## **0**

b

## **-1**

c

## **-1**

&#x20;PreviousNext&#x20;

### **Complete dry run table**

| Index | Char | Last seen | Contribution | Current appeal | Total appeal |
| ----- | ---- | --------- | ------------ | -------------- | ------------ |
| 0     | a    | -1        | 1            | 1              | 1            |
| 1     | b    | -1        | 2            | 3              | 4            |
| 2     | b    | 1         | 1            | 4              | 8            |
| 3     | c    | -1        | 4            | 8              | 16           |
| 4     | a    | 0         | 4            | 12             | 28           |

**Final answer = 28**

Appeal of all substrings ending at each index

a [0]

1

b [1]

3

b [2]

4

c [3]

8

a [4]

12

\\[ 1+3+4+8+12=28 \\]

## **7. Line-by-line code explanation**

**Initialize the last occurrence array:**

```
int[] lastSeen = new int[26];
Arrays.fill(lastSeen, -1);
```

There are 26 lowercase English letters. Initially, no character has appeared, so every index is initialized to `-1`.

**Initialize the appeal variables:**

```
long currentAppeal = 0;
long totalAppeal = 0;
```

We use `long` instead of `int` because the total appeal can exceed the maximum integer value.

**Convert the character into an array index:**

```
int ch = s.charAt(i) - 'a';
```

This maps characters from `'a'` to `'z'` into indices from `0` to `25`.

**Calculate the new contribution:**

```
currentAppeal += i - lastSeen[ch];
```

Calculate how many substrings receive an additional distinct character because of the current character.

**Update the answer:**

```
totalAppeal += currentAppeal;
```

Add the appeal of all substrings ending at the current index to the final answer.

**Update the last occurrence:**

```
lastSeen[ch] = i;
```

Store the current character's position for future calculations.

**Return the result:**

```
return totalAppeal;
```

## **8. Alternative optimal solution — Direct contribution**

We can also calculate the contribution of each character occurrence directly to the final answer.

For a character at index `i`:

- Possible starting positions: `i - lastSeen[ch]`
- Possible ending positions: `n - i`

Therefore:

\\[ Contribution=(i-prev)\times(n-i) \\]

```
import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            ans += (long) (i - lastSeen[ch]) * (n - i);

            lastSeen[ch] = i;
        }

        return ans;
    }
}
```

This approach counts every distinct character in every substring exactly once, by assigning its contribution to its first occurrence within that substring.

Both solutions are equally efficient. I recommend learning the first approach initially because it makes the incremental calculation easier to understand.

## **9. Complexity analysis**

| Approach             | Time complexity | Space complexity |
| -------------------- | --------------- | ---------------- |
| Brute force          | O(n²)           | O(26)            |
| Last occurrence + DP | **O(n)**        | **O(1)**         |
| Direct contribution  | **O(n)**        | **O(1)**         |

**Time complexity: O(n)** — We traverse the string only once.

**Space complexity: O(1)** — We use a fixed-size array of 26 elements, regardless of the input size.

Both optimal implementations are derived from the problem constraints; The last-occurrence + DP solution was submitted and accepted on LeetCode; the alternative was not submitted.

## **10. Key takeaways**

- Contribution counting technique.
- Last occurrence tracking.
- Dynamic programming with space optimization.
- Avoiding unnecessary substring generation.
- Handling integer overflow using `long`.

**Interview tip:** Whenever a problem asks for the sum of some property across all possible substrings or subarrays, consider calculating the contribution of each individual element instead of generating every substring or subarray.
