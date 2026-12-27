# **3894. Traffic Signal Color**

**Difficulty:** Easy\
**Topics:** Math, Conditional Statements\
**Problem Link:** [LeetCode 3894](https://leetcode.com/problems/traffic-signal-color/?utm_source=chatgpt.com)

## **1. Understanding the Problem**

You are given an integer `timer`, which represents the remaining time in seconds on a traffic signal.

Your task is to determine the current colour of the traffic signal based on the given rules.

**Green**

timer == 0

**Orange**

timer == 30

**Red**

30 < timer <= 90

**Invalid**

All other values

We do not need to calculate anything or simulate an actual traffic signal. We simply need to check which condition the given integer satisfies.

### **Example**

**Input:** `timer = 60`

Since 60 is greater than 30 and less than or equal to 90, we return `"Red"`.

**Output:** `"Red"`

## **2. Approach: If-Else Conditional Statements**

We can solve this problem using simple `if-else` statements.

### **Algorithm**

1. If `timer == 0`, return `"Green"`.
2. Otherwise, if `timer == 30`, return `"Orange"`.
3. Otherwise, if `timer > 30 && timer <= 90`, return `"Red"`.
4. If none of these conditions are satisfied, return `"Invalid"`.

There is no need to use loops, arrays, or any additional data structures.

## **3. Java Solution**

```java
class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        } else if (timer == 30) {
            return "Orange";
        } else if (timer > 30 && timer <= 90) {
            return "Red";
        } else {
            return "Invalid";
        }
    }
}
```

**Note:** I have assumed the method name is `trafficSignal`. If the LeetCode editor provides a different method name, retain that name and use the same logic.

## **4. How the Solution Works**

### **Step 1: Check for Green**

```java
if (timer == 0) {
    return "Green";
}
```

According to the problem, the signal is Green only when the timer is exactly 0.

### **Step 2: Check for Orange**

```java
else if (timer == 30) {
    return "Orange";
}
```

If the timer is exactly 30, the signal is Orange.

### **Step 3: Check for Red**

```java
else if (timer > 30 && timer <= 90) {
    return "Red";
}
```

The logical AND operator (`&&`) ensures that both conditions must be true:

- The timer must be greater than 30.
- The timer must be less than or equal to 90.

Therefore, every integer from 31 to 90 represents a Red signal.

### **Step 4: Handle Invalid Values**

```java
else {
    return "Invalid";
}
```

If none of the previous conditions are satisfied, the timer does not represent a valid traffic signal state.

## **5. Visual Representation**

## **6. Dry Run**

### **Example 1:&#x20;**`timer = 60`

| Condition     | Result  |
| ------------- | ------- |
| `timer == 0`  | False   |
| `timer == 30` | False   |
| `timer > 30`  | True    |
| `timer <= 90` | True    |
| Return        | `"Red"` |

### **Example 2:&#x20;**`timer = 5`

| Condition                   | Result      |
| --------------------------- | ----------- |
| `timer == 0`                | False       |
| `timer == 30`               | False       |
| `timer > 30 && timer <= 90` | False       |
| Return                      | `"Invalid"` |

## **7. Interactive Dry Run**

Change the timer below to understand how the algorithm evaluates different inputs.

Timer (seconds)

0

30

90

120

Output

# **"Red"**

30 < timer <= 90

Try boundary test cases

012930316090911000

## **8. Why This Solution Works**

The solution works because the problem defines four mutually exclusive cases.

| Timer range | Output  |
| ----------- | ------- |
| 0           | Green   |
| 1–29        | Invalid |
| 30          | Orange  |
| 31–90       | Red     |
| 91–1000     | Invalid |

Every possible input within the constraints belongs to exactly one of these cases.

The `if-else` structure ensures that only the matching condition is executed and the corresponding result is returned immediately.

Therefore, the algorithm always returns the correct traffic signal state.

## **9. Complexity Analysis**

| Complexity       | Value    | Reason                                  |
| ---------------- | -------- | --------------------------------------- |
| Time Complexity  | **O(1)** | A constant number of comparisons.       |
| Space Complexity | **O(1)** | No additional data structures are used. |

The solution is optimal in both time and space complexity.

## **10. Key Takeaways**

- Understanding conditional statements.
- Using logical operators such as `&&`.
- Handling inclusive and exclusive boundaries.
- Using early returns to simplify code.
- Identifying problems that can be solved in constant time.

**Final Verdict:** This is a straightforward implementation problem that tests basic conditional logic and boundary handling.