# **LeetCode 2086. Minimum Number of Food Buckets to Feed the Hamsters**



Medium

Greedy

String



## **1. Understanding the problem**

We are given a string `hamsters` containing two characters:

- `'H'` → A hamster is present.
- `'.'` → An empty position.

Our task is to place food buckets (`'B'`) at empty positions so that **every hamster has at least one food bucket immediately next to it** (left or right).

We need to return:

- The minimum number of buckets required.
- `-1` if it is impossible to feed every hamster.

### **Example walkthrough**

**Example 1:**

```
Input:  "H..H"
Output: 2

Placement: "HBHB"
```

We need two buckets because the hamsters are separated by empty positions and each needs an adjacent bucket.

**Example 2:**

```
Input:  ".H.H."
Output: 1

Placement: ".HBH."
```

One bucket at index `2` feeds both hamsters.

**Example 3:**

```
Input:  ".HHH."
Output: -1
```

The middle hamster cannot get a bucket on either side because both adjacent positions contain hamsters.

## **2. Java Solution (Greedy Approach)**

```

class Solution {
    public int minimumBuckets(String hamsters) {

        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 'H') {

                // Already fed by the left bucket
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Place bucket on the right if possible
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                }

                // Otherwise, place bucket on the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                }

                // No valid position available
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}

```

## **3. Explanation: How and Why does it work?**

We use a **Greedy Algorithm**.

Greedy means making the best possible choice at the current step to achieve the overall minimum.

Our strategy:

1. Traverse the string from left to right.
2. Whenever we find a hamster (`'H'`), check whether it is already fed by a bucket on its left.
3. If already fed, skip it.
4. Otherwise, try placing a bucket on its right.
5. If the right side is unavailable, try the left side.
6. If neither side is available, return `-1`.

### **Why do we prefer the right side?**

This is the most important part!

Suppose:

```
Input: ".H.H."
```

We start at index `1`.

If we place a bucket on the left:

```
"B H . H ."
```

The hamster at index `3` still needs another bucket.

But if we place it on the right:

```
". H B H ."
```

The same bucket feeds both hamsters.

**Therefore, placing the bucket on the right first gives the next hamster a chance to use the same bucket.**

That's the greedy choice.

## **4. Dry Run**

Let's dry-run:

```
hamsters = ".H.H."
```

Initial state:

```
Index:  0 1 2 3 4
String: . H . H .
```

**Iteration 1: i = 1**

- `arr[1] == 'H'`
- Left is `'.'`, so no bucket exists.
- Right is `'.'`, so place a bucket there.

# **. H**

# **B**

# **H .**

Buckets = 1

**Iteration 2: i = 3**

- `arr[3] == 'H'`
- Left position contains `'B'`.
- This hamster is already fed.
- Skip placing another bucket.

# **. H**

# **B**

# **H .**

Buckets = 1

**Final Answer**

# **1**

## **5. Complexity Analysis**

Let `n` be the length of the string.

| Complexity | Value | Reason                                        |
| ---------- | ----- | --------------------------------------------- |
| Time       | O(n)  | We traverse the string once.                  |
| Space      | O(n)  | We convert the string into a character array. |

The algorithm itself uses only constant extra variables, but the character array requires O(n) space.

## **6. Important Edge Cases**

| Input     | Output | Reason                           |
| --------- | ------ | -------------------------------- |
| `"H"`     | -1     | No adjacent position             |
| `"."`     | 0      | No hamster                       |
| `"H."`    | 1      | Bucket on right                  |
| `".H"`    | 1      | Bucket on left                   |
| `"HH"`    | -1     | No empty adjacent position       |
| `"H.H"`   | 1      | One bucket feeds both            |
| `"HH.HH"` | -1     | First two hamsters cannot be fed |

## **7. Key Takeaways**

Remember these three things:

1. **Check left first:** If a bucket already exists, the hamster is fed.
2. **Prefer right:** It can potentially feed the next hamster too.
3. **Return -1:** If neither adjacent position is empty.

This is a classic **Greedy + String Traversal** problem.

**Interview tip:** Whenever one placement can satisfy multiple upcoming elements, consider whether a greedy strategy can exploit that overlap.