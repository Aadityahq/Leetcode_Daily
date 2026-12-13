# **LeetCode 1844 – Replace All Digits with Characters**

Easy

String

ASCII / Character Manipulation

Let's understand this problem from the basics, including **what we need to do, how the code works, and why we use each operation.**

## **1. Understand the problem**

We are given a string `s` containing lowercase English letters and digits.

There is a specific pattern:

- Even indices (0, 2, 4, ...) contain letters.
- Odd indices (1, 3, 5, ...) contain digits.

We need to replace every digit with a new character.

How do we get the new character?

We take the character immediately before the digit and shift it forward in the alphabet by the digit's value.

For example:

`shift('a', 1) = 'b'`

Because if we move one position forward from `a`, we get `b`.

Similarly:

- `shift('a', 2) = 'c'`
- `shift('b', 3) = 'e'`
- `shift('x', 0) = 'x'`

**Our goal:** Replace all digits with their corresponding shifted characters and return the modified string.

## **2. Understand the examples**

**Example 1:**

```
Input:  s = "a1c1e1"
Output:    "abcdef"
```

Let's understand each replacement:

| Index | Original | Operation   | Result |
| ----- | -------- | ----------- | ------ |
| 0     | a        | No change   | a      |
| 1     | 1        | shift(a, 1) | b      |
| 2     | c        | No change   | c      |
| 3     | 1        | shift(c, 1) | d      |
| 4     | e        | No change   | e      |
| 5     | 1        | shift(e, 1) | f      |

Final string: `"abcdef"`

**Example 2:**

```
Input:  s = "a1b2c3d4e"
Output:    "abbdcfdhe"
```

Here:

- `shift('a', 1)` = `b`
- `shift('b', 2)` = `d`
- `shift('c', 3)` = `f`
- `shift('d', 4)` = `h`

Final string: `"abbdcfdhe"`

## **3. Your Java solution**

```

class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();

        for (int i = 1; i < chars.length; i += 2) {
            chars[i] = (char) (chars[i - 1] + (chars[i] - '0'));
        }

        return new String(chars);
    }
}

```

## **4. Step-by-step code explanation: How and Why?**

Let's understand every line.

### **Step 1: Convert String into Character Array**

```
char[] chars = s.toCharArray();
```

**How does it work?**

The `toCharArray()` method converts a String into an array of characters.

For example:

```
String s = "a1c1e1";
char[] chars = s.toCharArray();
```

Now the array looks like this:

CHARACTER ARRAY

**a**

0

**1**

1

**c**

2

**1**

3

**e**

4

**1**

5

**Why do we use it?**

In Java, String is immutable. This means we cannot directly change an individual character inside an existing String.

For example, we cannot write:

```
s[1] = 'b'; // Invalid
```

But a character array is mutable, which means we can modify its individual elements.

That's why we convert the String into a character array.

### **Step 2: Traverse Only Odd Indices**

```
for (int i = 1; i < chars.length; i += 2)
```

Let's break this loop into three parts.

**1.&#x20;**`int i = 1`

Why start from index 1?

Because the problem guarantees that digits are present at odd indices.

Our string:

```
"a1c1e1"
```

Its indices are:

| Index | 0      | 1     | 2      | 3     | 4      | 5     |
| ----- | ------ | ----- | ------ | ----- | ------ | ----- |
| Value | a      | 1     | c      | 1     | e      | 1     |
| Type  | Letter | Digit | Letter | Digit | Letter | Digit |

So, we start at index 1 to process the first digit.

**2.&#x20;**`i < chars.length`

Why?

We need to continue the loop until we reach the end of the array.

For `"a1c1e1"`, the length is 6, so valid indices are 0 to 5.

**3.&#x20;**`i += 2`

Why increase by 2?

Because we only need to visit odd indices.

Our loop visits:

`1 → 3 → 5`

We don't need to visit even indices because they already contain letters.

**Remember:** We use `i += 2` to skip every even index.

### **Step 3: Replace the Digit with a Shifted Character**

This is the most important line of the solution.

```
chars[i] = (char) (chars[i - 1] + (chars[i] - '0'));
```

Let's break this into smaller parts.

**Part A:&#x20;**`chars[i - 1]`

It gives us the character immediately before the current digit.

For example, when `i = 1`:

```
chars[i - 1] = chars[0] = 'a';
```

Why?

Because we need the previous character to perform the shift operation.

**Part B:&#x20;**`chars[i] - '0'`

This converts a digit character into an integer.

For example:

```
chars[i] = '1';
```

But `'1'` is a character, not an integer.

In Java, characters have ASCII/Unicode numeric values.

| Character | ASCII value |
| --------- | ----------- |
| `'0'`     | 48          |
| `'1'`     | 49          |
| `'2'`     | 50          |
| `'3'`     | 51          |
| `'4'`     | 52          |

So:

```
'1' - '0' = 49 - 48 = 1
```

Similarly:

```
'3' - '0' = 51 - 48 = 3
```

**Why subtract&#x20;**`'0'`**?**

Because we need the actual numeric value of the digit to shift the previous character.

**Part C:&#x20;**`chars[i - 1] + (chars[i] - '0')`

Now we add the previous character and the digit value.

For example:

```
'a' + 1
```

The ASCII value of `'a'` is 97.

Therefore:

```
97 + 1 = 98
```

ASCII value 98 represents `'b'`.

So we get the shifted character.

**Part D:&#x20;**`(char)`

```
(char) (chars[i - 1] + (chars[i] - '0'))
```

Why do we need typecasting?

Because adding a character and an integer produces an integer in Java.

But our array is of type `char[]`.

Therefore, we convert the resulting integer back into a character using `(char)`.

Finally, we assign it to:

```
chars[i]
```

This replaces the original digit with the shifted character.

## **5. Complete Dry Run**

Let's execute your code using:

```
s = "a1c1e1";
```

Initially:

INITIAL ARRAY

**a**

0

**1**

1

**c**

2

**1**

3

**e**

4

**1**

5

**Iteration 1: i = 1**

```
chars[1] = (char) ('a' + ('1' - '0'));
```

Calculation: `97 + 1 = 98 = 'b'`

**a**

0

**b**

1

**c**

2

**1**

3

**e**

4

**1**

5

**Iteration 2: i = 3**

```
chars[3] = (char) ('c' + ('1' - '0'));
```

Calculation: `99 + 1 = 100 = 'd'`

**a**

0

**b**

1

**c**

2

**d**

3

**e**

4

**1**

5

**Iteration 3: i = 5**

```
chars[5] = (char) ('e' + ('1' - '0'));
```

Calculation: `101 + 1 = 102 = 'f'`

**a**

0

**b**

1

**c**

2

**d**

3

**e**

4

**f**

5

Final Output: abcdef

Notice that we only modify odd indices. The original letters at even indices remain unchanged.

### **Step 4: Convert Character Array Back into String**

```
return new String(chars);
```

**How does it work?**

After all replacements, our array contains:

```
['a', 'b', 'c', 'd', 'e', 'f']
```

We convert it back into a String:

```
"abcdef"
```

We return this String as our answer.

## **6. Complexity Analysis**

Let `n` be the length of the input string.

| Complexity | Value | Explanation                                    |
| ---------- | ----- | ---------------------------------------------- |
| Time       | O(n)  | We visit approximately half of the characters. |
| Space      | O(n)  | We create a character array of size n.         |

The loop itself takes O(n/2), which simplifies to O(n).

## **7. What should you remember for interviews?**

There are four important Java concepts used in this problem:

1. **String immutability:** Why we convert String into `char[]`.
2. **Odd index traversal:** Why we start at 1 and increment by 2.
3. **Character arithmetic:** Why we subtract `'0'` to convert a digit character into an integer.
4. **Typecasting:** Why we use `(char)` after adding an integer to a character.

## **8. Test Your Understanding**

Try answering these three questions without looking at the explanation.

**Quick knowledge check**

0/3 answered

**Q1. Why do we start the loop from index 1?**

Because the first character is always a digit

Because digits are present at odd indices

Because Java arrays start from index 1

**Q2. What is the result of 'c' + ('3' - '0') after typecasting to char?**

f

e

d

**Q3. Why do we use (char) in the replacement statement?**

To convert String into an array

To convert an integer result back into a character

To convert a character into a digit

Check answers

**My advice:** Don't just memorize this solution. Understand why `chars[i] - '0'` works and why character arithmetic needs typecasting. These two concepts are useful in many Java string and array problems.