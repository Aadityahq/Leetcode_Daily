# 1961. Check If String Is a Prefix of Array

## Problem Statement

Given a string `s` and an array of strings `words`,
determine whether `s` can be formed by concatenating
the first `k` strings of `words`, where `k` is positive
and does not exceed the length of the array.

Return `true` if possible; otherwise, return `false`.

## Approach: Prefix Matching

Instead of creating a new string by concatenating
the words, we use the `startsWith()` method to
directly compare each word with the given string.

### Algorithm

1. Initialize `index = 0` to track the current
   matching position in `s`.
2. Traverse each word in the `words` array.
3. Check whether the current word matches the
   string `s` starting from `index`.
   - If it does not match, return `false`.
4. Increase `index` by the length of the current word.
5. If `index` becomes equal to the length of `s`,
   return `true`.
6. If all words are processed without completely
   matching `s`, return `false`.

## Java Solution

```java
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int index = 0;

        for (String word : words) {
            if (!s.startsWith(word, index)) {
                return false;
            }

            index += word.length();

            if (index == s.length()) {
                return true;
            }
        }

        return false;
    }
}
```

## Dry Run

### Example 1

**Input:**

s = "iloveleetcode"

words = ["i", "love", "leetcode", "apples"]

| Word | Previous Index | Updated Index | Match |
|------|----------------|---------------|-------|
| i | 0 | 1 | Yes |
| love | 1 | 5 | Yes |
| leetcode | 5 | 13 | Yes |

Now, index = 13 and s.length() = 13.

Therefore, return `true`.

**Output:** true

### Example 2

**Input:**

s = "iloveleetcode"

words = ["apples", "i", "love", "leetcode"]

The first word "apples" does not match the
beginning of "iloveleetcode".

Therefore, return `false`.

**Output:** false

## Complexity Analysis

- **Time Complexity:** O(n), where n is the length
  of string `s`. Each matched character is
  examined at most once.

- **Space Complexity:** O(1), because no additional
  string or data structure is created.

## Key Takeaways

- Use `startsWith()` for efficient prefix matching.
- Avoid unnecessary string concatenation.
- Maintain an index to track matched characters.
- Return early when a mismatch is found.
- The entire word must match; partial word
  matching is not allowed.

````

**Time Complexity:** O(n)\
**Space Complexity:** O(1)

This approach avoids unnecessary string concatenation and uses constant auxiliary space.