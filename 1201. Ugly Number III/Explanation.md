# **LeetCode 1201 – Ugly Number III**

**Difficulty:** Medium\
**Topic:** Binary Search, Math, Number Theory, LCM, Inclusion-Exclusion Principle

## **1. Understanding the Problem**

We are given four integers:

- `n` – The position of the ugly number we need to find.
- `a`, `b`, `c` – Divisors.

An **ugly number** is a positive integer that is divisible by at least one of `a`, `b`, or `c`.

Our task is to return the `nth` ugly number.

### **Example**

```
Input: n = 3, a = 2, b = 3, c = 5

Output: 4
```

Let's list the ugly numbers:

| Number | Divisible by | Ugly? |
| ------ | ------------ | ----- |
| 1      | None         | No    |
| 2      | 2            | Yes   |
| 3      | 3            | Yes   |
| 4      | 2            | Yes   |
| 5      | 5            | Yes   |
| 6      | 2 and 3      | Yes   |
| 7      | None         | No    |
| 8      | 2            | Yes   |

The sequence is:

```
2, 3, 4, 5, 6, 8, 9, 10...
```

The third ugly number is **4**.

## **2. How should we approach this problem?**

A straightforward approach would be:

1. Start checking numbers from 1.
2. Check whether each number is divisible by `a`, `b`, or `c`.
3. If divisible by at least one, increase our count.
4. When the count becomes `n`, return that number.

However, constraints tell us:

```
1 <= n, a, b, c <= 10^9
```

The answer can be as large as:

```
2 * 10^9
```

Checking every number individually would be too slow.

**We need Binary Search on Answer.**

But first, we need to understand how to count ugly numbers up to a given number.

## **3. Important concept: Inclusion-Exclusion Principle**

Suppose we want to count how many numbers from `1` to `x` are divisible by `a`, `b`, or `c`.

We can initially count:

- Numbers divisible by `a`.
- Numbers divisible by `b`.
- Numbers divisible by `c`.

The count is:

\\[ \left\lfloor\frac{x}{a}\right\rfloor+ \left\lfloor\frac{x}{b}\right\rfloor+ \left\lfloor\frac{x}{c}\right\rfloor \\]

But there is a problem!

Some numbers are divisible by multiple divisors, so we count them more than once.

For example:

```
a = 2
b = 3
c = 5
x = 10
```

Numbers divisible by 2:

```
2, 4, 6, 8, 10
```

Numbers divisible by 3:

```
3, 6, 9
```

Numbers divisible by 5:

```
5, 10
```

Here, `6` is counted twice, and `10` is also counted twice.

To fix this, we subtract the numbers divisible by both `a` and `b`, both `a` and `c`, and both `b` and `c`.

How do we find numbers divisible by both?

We use **LCM (Least Common Multiple).**

\\[ LCM(a,b)=\frac{a\times b}{GCD(a,b)} \\]

Finally, numbers divisible by all three have been subtracted too many times, so we add them back.

Our final formula becomes:

\\[ \begin{aligned} count(x) = &\left\lfloor\frac{x}{a}\right\rfloor+ \left\lfloor\frac{x}{b}\right\rfloor+ \left\lfloor\frac{x}{c}\right\rfloor\\\ &-\left\lfloor\frac{x}{lcm(a,b)}\right\rfloor\\\ &-\left\lfloor\frac{x}{lcm(b,c)}\right\rfloor\\\ &-\left\lfloor\frac{x}{lcm(a,c)}\right\rfloor\\\ &+\left\lfloor\frac{x}{lcm(a,b,c)}\right\rfloor \end{aligned} \\]

This formula gives us the number of ugly numbers from `1` to `x`.

## **4. Why Binary Search?**

Now comes the important observation.

Suppose:

```
n = 3
a = 2
b = 3
c = 5
```

We want the third ugly number.

Instead of generating every ugly number, we can ask:

**How many ugly numbers are present up to 4?**

```
2, 3, 4
```

Count = 3.

Therefore, 4 could be our answer.

What if we check 3?

```
2, 3
```

Count = 2.

We need 3 ugly numbers, so 3 is too small.

This gives us a monotonic property:

- If `count(x) >= n`, then `x` might be our answer or larger than necessary.
- If `count(x) < n`, then `x` is too small.

Therefore, we can use Binary Search to find the **smallest number whose ugly-number count is at least&#x20;**`n`**.**

## **5. Java Solution**

```

class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long left = 1;
        long right = 2000000000L;

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);

        long abc = lcm(ab, c);

        while (left < right) {

            long mid = left + (right - left) / 2;

            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / bc - mid / ac
                       + mid / abc;

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}

```

## **6. Dry Run**

Let's understand the binary search with:

```
n = 3
a = 2
b = 3
c = 5
```

First, calculate LCM:

```
LCM(2, 3) = 6
LCM(3, 5) = 15
LCM(2, 5) = 10
LCM(2, 3, 5) = 30
```

Our counting formula becomes:

\\[ count(x)=\frac{x}{2}+\frac{x}{3}+\frac{x}{5} -\frac{x}{6}-\frac{x}{15}-\frac{x}{10} +\frac{x}{30} \\]

For illustration, let's check some values:

| x  | Ugly numbers up to x    | Count |
| -- | ----------------------- | ----- |
| 3  | 2, 3                    | 2     |
| 4  | 2, 3, 4                 | 3     |
| 5  | 2, 3, 4, 5              | 4     |
| 6  | 2, 3, 4, 5, 6           | 5     |
| 10 | 2, 3, 4, 5, 6, 8, 9, 10 | 8     |

Binary search starts with:

```
left = 1
right = 2000000000
```

It repeatedly checks the middle value.

- If the count is at least 3, move `right` to `mid`.
- Otherwise, move `left` to `mid + 1`.

Eventually:

```
left = 4
right = 4
```

Answer = 4

## **7. Understanding the Binary Search Conditions**

This is the most important part of the solution.

```
if (count >= n) {
    right = mid;
} else {
    left = mid + 1;
}
```

**Why&#x20;**`count >= n`**?**

Because we need the smallest number that contains at least `n` ugly numbers.

If the count is already greater than or equal to `n`, the answer could be `mid` or something smaller.

So we move left:

```
right = mid;
```

If the count is less than `n`, there aren't enough ugly numbers.

So we must search in the right half:

```
left = mid + 1;
```

We use `left < right` because we are finding the smallest valid answer.

## **8. Why do we use&#x20;**`long`**&#x20;instead of&#x20;**`int`**?**

The constraints allow:

```
a, b, c <= 10^9
```

When calculating LCM, multiplication can overflow the `int` range.

For example:

```
a = 1000000000
b = 999999999
```

Their LCM can be very large.

Therefore, we use:

```
long
```

Also, notice this implementation:

```
return (a / gcd(a, b)) * b;
```

Instead of:

```
return (a * b) / gcd(a, b);
```

Dividing before multiplying reduces the risk of overflow.

## **9. Complexity Analysis**

Let `MAX = 2 * 10^9`.

| Operation             | Complexity               |
| --------------------- | ------------------------ |
| GCD                   | \\(O(\log(\min(a,b)))\\) |
| LCM calculations      | \\(O(\log(\min(a,b)))\\) |
| Binary Search         | \\(O(\log(MAX))\\)       |
| Counting ugly numbers | \\(O(1)\\)               |

**Total Time Complexity:**

\\[ O(\log(MAX)+\log(\max(a,b,c))) \\]

**Space Complexity:**

\\[ O(1) \\]

No extra arrays or data structures are required.

## **10. Important Interview Takeaways**

Remember these concepts from this problem:

1. **Binary Search on Answer:** Use it when searching for the smallest value satisfying a monotonic condition.
2. **Inclusion-Exclusion Principle:** Helps count elements belonging to multiple overlapping sets.
3. **LCM:** Helps find numbers divisible by multiple divisors.
4. **GCD:** Used to calculate LCM efficiently.
5. **Overflow:** Use `long` when multiplication can exceed the `int` range.

### **Test your understanding**

**Check your understanding**

**1. Why do we subtract LCM(a, b) from the count?**

To remove numbers counted twice

To remove numbers not divisible by a

To increase the count

**2. Why do we add LCM(a, b, c) back?**

To remove duplicates

Because numbers divisible by all three were subtracted too many times

To make binary search faster

**3. When count(mid) >= n, what should we do?**

left = mid + 1

right = mid

Stop immediately

0 of 3 answered

Reset

**Final takeaway:** The main trick in this problem is not binary search itself. It is developing an efficient `count(mid)` function using the Inclusion-Exclusion Principle and LCM. Once we have that function, binary search becomes straightforward.