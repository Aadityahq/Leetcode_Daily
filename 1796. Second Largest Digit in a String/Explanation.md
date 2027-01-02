# [1796. Second Largest Digit in a String](https://leetcode.com/problems/second-largest-digit-in-a-string/)

**Difficulty:** Easy  
**Topics:** String, Hash Table

## 1. Problem Explanation

You are given an alphanumeric string `s` containing lowercase English letters and digits.

Your task is to find the **second largest distinct digit** present in the string.

- Ignore all alphabetic characters.
- Duplicate digits should be counted only once.
- If fewer than two distinct digits exist, return `-1`.

### Example 1

**Input:** `s = "dfa12321afd"`

- Extract digits → `[1, 2, 3, 2, 1]`
- Distinct digits → `[1, 2, 3]`
- Largest digit → `3`
- Second largest digit → `2`

**Output:** `2`

### Example 2

**Input:** `s = "abc1111"`

- Extract digits → `[1, 1, 1, 1]`
- Distinct digits → `[1]`
- Largest digit → `1`
- Second largest digit → Does not exist.

**Output:** `-1`

### Example 3

**Input:** `s = "abc987990"`

- Distinct digits → `[9, 8, 7, 0]`
- Largest digit → `9`
- Second largest digit → `8`

**Output:** `8`

---

## 2. Optimal Approach — Single Traversal

### Intuition

Instead of storing all digits and sorting them, we can maintain two variables while traversing the string.

- `largest` → Stores the largest digit encountered so far.
- `secondLargest` → Stores the second largest distinct digit encountered so far.

Initially, both variables are set to `-1`.

## 3. Java Solution

```java
class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                int digit = ch - '0';

                if (digit > largest) {
                    secondLargest = largest;
                    largest = digit;
                } 
                else if (digit < largest && digit > secondLargest) {
                    secondLargest = digit;
                }
            }
        }

        return secondLargest;
    }
}
```

---

## 4. Step-by-Step Code Explanation

### Step 1. Initialise two variables

```java
int largest = -1;
int secondLargest = -1;
```

**Why initialise with `-1`?**

All valid digits range from `0` to `9`.

Since `-1` is smaller than every possible digit, we can use it to represent a missing digit.

If no second largest digit exists, the method automatically returns `-1`.

### Step 2. Traverse the string

```java
for (int i = 0; i < s.length(); i++) {
    char ch = s.charAt(i);
```

We iterate through every character of the string using `charAt(i)`.

For example, `"abc123"` contains the characters `'a'`, `'b'`, `'c'`, `'1'`, `'2'`, `'3'`.

### Step 3. Check whether the character is a digit

```java
if (Character.isDigit(ch)) {
```

`Character.isDigit()` is a built-in Java method that checks whether a character is a digit.

| Character | Result |
|---|---|
| `'a'` | false |
| `'5'` | true |
| `'b'` | false |
| `'0'` | true |

This allows us to ignore all alphabetic characters.

### Step 4. Convert the character into an integer

```java
int digit = ch - '0';
```

**How does `ch - '0'` work?**

Digit characters have consecutive Unicode values.

| Character | Unicode decimal value |
|---|---:|
| `'0'` | 48 |
| `'1'` | 49 |
| `'2'` | 50 |
| `'3'` | 51 |
| `'5'` | 53 |
| `'9'` | 57 |

For example, if `ch = '5'`,

```java
int digit = '5' - '0';
          = 53 - 48;
          = 5;
```

This converts the character `'5'` into the integer `5`.

### Step 5. Update the largest digit

```java
if (digit > largest) {
    secondLargest = largest;
    largest = digit;
}
```

If the current digit is greater than the largest digit, the previous largest becomes the second largest.

Suppose we have

```java
largest = 5;
secondLargest = 3;
digit = 8;
```

Since `8 > 5`, we update both variables.

```java
secondLargest = 5;
largest = 8;
```

**Why is the order of assignment important?**

We must save the previous largest value before replacing it. Otherwise, we would lose that value.

### Step 6. Update the second largest digit

```java
else if (digit < largest && digit > secondLargest) {
    secondLargest = digit;
}
```

This condition checks two things.

| Condition | Purpose |
|---|---|
| `digit < largest` | Prevents duplicate largest digits from being considered. |
| `digit > secondLargest` | Ensures the current digit is a better second largest candidate. |

Suppose we have

```java
largest = 9;
secondLargest = 4;
digit = 7;
```

Checking the condition,

```java
7 < 9 && 7 > 4
true  && true
```

Therefore,

```java
secondLargest = 7;
```

### Step 7. Return the answer

```java
return secondLargest;
```

After traversing the entire string, `secondLargest` contains the required answer.

If fewer than two distinct digits exist, it remains `-1`.

---

## 5. Dry Run

### Input

```java
s = "dfa12321afd"
```

### Initialisation

```java
largest = -1
secondLargest = -1
```

| Index | Character | Digit | largest | secondLargest | Action |
|---:|:---:|:---:|---:|---:|---|
| 0 | d | — | -1 | -1 | Ignore |
| 1 | f | — | -1 | -1 | Ignore |
| 2 | a | — | -1 | -1 | Ignore |
| 3 | 1 | 1 | 1 | -1 | Update largest |
| 4 | 2 | 2 | 2 | 1 | Update both |
| 5 | 3 | 3 | 3 | 2 | Update both |
| 6 | 2 | 2 | 3 | 2 | Already second largest |
| 7 | 1 | 1 | 3 | 2 | Smaller digit |
| 8 | a | — | 3 | 2 | Ignore |
| 9 | f | — | 3 | 2 | Ignore |
| 10 | d | — | 3 | 2 | Ignore |

### Final Result

```java
largest = 3
secondLargest = 2
```

**Output:** `2` ✅

---

## 6. Why This Solution Works

During traversal, there are only three possible cases for every digit.

### Case 1 — Current digit is greater than the largest

The previous largest becomes the second largest, and the current digit becomes the largest.

### Case 2 — Current digit is between the largest and second largest

Only the second largest needs to be updated.

### Case 3 — Current digit is a duplicate or too small

No update is required.

These three cases ensure that after processing every character, both variables always represent the two largest distinct digits encountered so far, with `-1` representing any missing value.

---

## 7. Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time Complexity | **O(n)** | We traverse the string only once. |
| Space Complexity | **O(1)** | We use a fixed number of variables. |

Here, `n` is the length of the string.

---

## 8. Edge Cases

| Input | Output | Reason |
|---|---:|---|
| `"abc"` | -1 | No digits |
| `"a1b"` | -1 | Only one digit |
| `"11111"` | -1 | All digits are identical |
| `"98765"` | 8 | Descending digits |
| `"12345"` | 4 | Ascending digits |
| `"a0b1"` | 0 | Zero is a valid digit |
| `"9998"` | 8 | Duplicate largest digits |
| `"0000"` | -1 | Only one distinct digit |

---

## 9. Interview Explanation

> I maintain two variables to track the largest and second largest distinct digits. I traverse the string once and ignore alphabetic characters. Whenever I encounter a digit greater than the current largest, I move the previous largest to the second largest and update the largest. Otherwise, if the digit is strictly between both values, I update the second largest. This handles duplicates efficiently and achieves O(n) time complexity with O(1) auxiliary space.

**Pattern to remember:** Tracking the two largest distinct elements in a single traversal. This technique can also be applied to arrays and other similar problems.