# **3545. Minimum Deletions for At Most K Distinct Characters**

**Difficulty:**&#x20;

Easy



**Topics:** String, Hashing, Greedy, Sorting

[LeetCode Problem 3545](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/?utm_source=chatgpt.com)

## **1. Understanding the problem**

We are given a string `s` containing lowercase English letters and an integer `k`.

Our task is to delete the minimum number of characters such that the resulting string contains **at most&#x20;**`k`**&#x20;distinct characters**.

Distinct characters mean unique characters, regardless of how many times they appear.

For example:

```
s = "aaabbc"
k = 2
```

## **a**

## **a**

## **a**

## **b**

## **b**

## **c**

Distinct characters = 3

Delete 'c'

## **a**

## **a**

## **a**

## **b**

## **b**

Distinct characters = 2

**Minimum deletions**

# **1**

We can remove all occurrences of:

- `'a'` → 3 deletions.
- `'b'` → 2 deletions.
- `'c'` → 1 deletion.

Removing `'c'` is the optimal choice because it requires the fewest deletions.

## **2. Intuition — How and why?**

The main observation is that deleting only some occurrences of a character does not reduce the number of distinct characters.

For example, if a character appears five times, we must delete all five occurrences to remove that character from the distinct character count.

Therefore, we should always remove characters having the **lowest frequency first**.

Consider:

```
s = "aaaabbbccde"
k = 2
```

Character frequencies

a

4

Keep

b

3

Keep

c

2

Delete

d

1

Delete

e

1

Delete

Minimum deletions\
**2 + 1 + 1 = 4**

There are 5 distinct characters, but we can keep only 2.

Number of distinct characters to remove:

\\[ 5-2=3 \\]

We remove `'d'`, `'e'` and `'c'` because they have the lowest frequencies.

This is called a **Greedy Approach** because we choose the least expensive option at every step.

## **3. Approach — Frequency Array + Sorting**

**Step 1:** Create a frequency array of size 26 because there are only 26 lowercase English letters.

**Step 2:** Count the frequency of each character and the total number of distinct characters.

**Step 3:** If the number of distinct characters is already less than or equal to `k`, return `0`.

**Step 4:** Sort the frequency array in ascending order.

**Step 5:** Remove characters with the smallest non-zero frequencies until the number of distinct characters becomes `k`.

**Step 6:** Return the total number of deletions.

## **4. Java solution**

```
import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];
        int distinct = 0;

        // Count character frequencies
        for (char ch : s.toCharArray()) {

            if (freq[ch - 'a'] == 0) {
                distinct++;
            }

            freq[ch - 'a']++;
        }

        // No deletions required
        if (distinct <= k) {
            return 0;
        }

        // Sort frequencies in ascending order
        Arrays.sort(freq);

        int deletions = 0;

        // Remove characters with minimum frequency
        for (int count : freq) {

            if (distinct <= k) {
                break;
            }

            if (count > 0) {
                deletions += count;
                distinct--;
            }
        }

        return deletions;
    }
}
```

## **5. Code explanation**

### **Step 1: Initialise the frequency array**

```
int[] freq = new int[26];
int distinct = 0;
```

The frequency array stores the number of occurrences of each lowercase English letter.

The expression `ch - 'a'` converts a character into its corresponding array index.

| Character | Expression  | Index |
| --------- | ----------- | ----- |
| a         | `'a' - 'a'` | 0     |
| b         | `'b' - 'a'` | 1     |
| c         | `'c' - 'a'` | 2     |
| y         | `'y' - 'a'` | 24    |
| z         | `'z' - 'a'` | 25    |

### **Step 2: Count frequencies and distinct characters**

```
for (char ch : s.toCharArray()) {

    if (freq[ch - 'a'] == 0) {
        distinct++;
    }

    freq[ch - 'a']++;
}
```

If the frequency of a character is initially zero, it means we are encountering that character for the first time.

Therefore, we increment `distinct`.

We then increment its frequency regardless of whether it is a new or existing character.

### **Step 3: Check whether deletions are required**

```
if (distinct <= k) {
    return 0;
}
```

If the string already satisfies the condition, there is no need to delete anything.

### **Step 4: Sort the frequency array**

```
Arrays.sort(freq);
```

Sorting places smaller frequencies before larger frequencies.

For example:

```
Before: [4, 3, 2, 1, 1, 0, ..., 0]

After:  [0, 0, ..., 0, 1, 1, 2, 3, 4]
```

This allows us to remove the least frequent characters first.

### **Step 5: Perform greedy deletions**

```
for (int count : freq) {

    if (distinct <= k) {
        break;
    }

    if (count > 0) {
        deletions += count;
        distinct--;
    }
}
```

We skip zero frequencies because they represent characters that do not exist in the string.

Whenever we remove a character completely:

- `deletions += count` adds the number of occurrences removed.
- `distinct--` decreases the number of distinct characters by one.

Once `distinct <= k`, we stop.

## **6. Dry run**

**Input:**

```
s = "yyyzz"
k = 1
```

Frequency count:

| Character | Frequency |
| --------- | --------- |
| y         | 3         |
| z         | 2         |

Initially:

```
distinct = 2
deletions = 0
```

After sorting, the non-zero frequencies are `[2, 3]`.

**Step 1 of 4**

k = 1

y

y

y

z

z

y

3

z

2

Distinct characters

# **2**

Total deletions

# **0**

Count the character frequencies.

&#x20;PreviousNext&#x20;

**Output:** `2`

## **7. Why does the greedy approach work?**

Suppose we have `d` distinct characters.

To satisfy the given condition, we must completely remove at least `d - k` distinct characters when `d > k`.

Let the sorted frequencies be:

\\[ f_1 \leq f_2 \leq f_3 \leq \cdots \leq f_d \\]

The minimum possible deletion cost is:

\\[ \text{Minimum deletions}=\sum\_{i=1}^{d-k}f_i \\]

If we choose to remove a character with a higher frequency instead of a lower-frequency character, the number of distinct characters removed remains the same, but the deletion cost increases or stays equal.

Therefore, removing the smallest frequencies always produces an optimal answer.

## **8. Complexity analysis**

Let `n` be the length of the string.

| Operation                  | Complexity   |
| -------------------------- | ------------ |
| Counting frequencies       | O(n)         |
| Sorting frequency array    | O(26 log 26) |
| Traversing frequency array | O(26)        |
| Frequency array space      | O(26)        |

Since 26 is a constant:

Time complexity

# **O(n)**

Linear time

Auxiliary space complexity

# **O(n)**

Due to toCharArray()

To achieve **O(1) auxiliary space**, replace the enhanced for loop with an index-based loop:

```
for (int i = 0; i < s.length(); i++) {
    int index = s.charAt(i) - 'a';

    if (freq[index] == 0) {
        distinct++;
    }

    freq[index]++;
}
```

This avoids creating an additional character array.

## **9. Key takeaways**

- Use a frequency array when the character range is fixed.
- Removing a distinct character requires deleting all its occurrences.
- Sorting frequencies enables an optimal greedy solution.
- Always remove the least frequent characters first when minimising deletion costs.

**Pattern to remember:** Frequency Counting + Sorting + Greedy.

I chose the frequency array instead of a HashMap because the problem is restricted to lowercase English letters. The solution is reasoned through the given examples but has not been submitted to the LeetCode judge.