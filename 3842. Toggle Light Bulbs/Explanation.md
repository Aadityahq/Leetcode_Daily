The error occurs because LeetCode passes a `List<Integer>` as input, but your method expects an `int[]`.

Change the method parameter from `int[] bulbs` to `List<Integer> bulbs`.

# 3842. Toggle Light Bulbs

**Difficulty:** Easy  
**Approach:** Boolean Array + Simulation

## 1. Correct Java Solution

```java
import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        boolean[] state = new boolean[101];
        
        for (int bulb : bulbs) {
            state[bulb] = !state[bulb];
        }
        
        List<Integer> result = new ArrayList<>();
        
        for (int i = 1; i <= 100; i++) {
            if (state[i]) {
                result.add(i);
            }
        }
        
        return result;
    }
}
```

## 2. Understanding the Problem

We have 100 light bulbs numbered from `1` to `100`. Initially, all bulbs are OFF.

Whenever we encounter a bulb number in the input, we toggle its state.

- OFF → ON
- ON → OFF

Finally, return all bulbs that are ON in ascending order.

## 3. Intuition

Observe what happens when a bulb appears multiple times.

| Occurrences | Final State |
|---|---|
| 0 | OFF |
| 1 | ON |
| 2 | OFF |
| 3 | ON |
| 4 | OFF |
| 5 | ON |

**Key observation**

- Odd frequency → ON
- Even frequency → OFF

We can directly toggle each bulb using a boolean array without explicitly counting its frequency.

## 4. Step-by-Step Code Explanation

### Step 1 — Create a boolean array

```java
boolean[] state = new boolean[101];
```

Java initializes every element of a boolean array to `false`.

- `false` represents OFF.
- `true` represents ON.

**Why size 101?**

Bulbs are numbered from `1` to `100`. An array of size `101` provides indices from `0` to `100`, allowing us to use bulb numbers directly. Index `0` remains unused.

### Step 2 — Toggle each bulb

```java
for (int bulb : bulbs) {
    state[bulb] = !state[bulb];
}
```

The `!` operator is the logical NOT operator. It reverses the current boolean value.

```java
!false = true
!true  = false
```

Therefore, every occurrence automatically switches the bulb's state.

### Step 3 — Collect all ON bulbs

```java
List<Integer> result = new ArrayList<>();

for (int i = 1; i <= 100; i++) {
    if (state[i]) {
        result.add(i);
    }
}
```

We traverse from `1` to `100` and add every bulb whose state is `true`.

**Why is sorting unnecessary?**

We are already traversing bulb numbers in ascending order, so the result is automatically sorted.

### Step 4 — Return the answer

```java
return result;
```

If all bulbs are OFF, the result list remains empty.

## 5. Dry Run

**Input**

```java
bulbs = [10, 30, 20, 10]
```

Initially, all bulbs are OFF.

| Iteration | Bulb | Previous State | New State | Bulbs ON |
|---|---|---|---|---|
| 1 | 10 | OFF | ON | [10] |
| 2 | 30 | OFF | ON | [10, 30] |
| 3 | 20 | OFF | ON | [10, 20, 30] |
| 4 | 10 | ON | OFF | [20, 30] |

**Output**

```java
[20, 30]
```

## 6. Complexity Analysis

| Complexity | Value | Reason |
|---|---|---|
| Time Complexity | **O(n)** | O(n + 100), where 100 is constant |
| Auxiliary Space | **O(1)** | Fixed-size boolean array of 101 elements |

## 7. Why This Approach Works

Every pair of toggles cancels itself out. Since every bulb starts OFF, only bulbs toggled an odd number of times remain ON.

The boolean array maintains this state throughout the traversal, and the final loop guarantees ascending order.

**Patterns to remember for future problems**

- Simulation
- Boolean array
- Odd-even frequency (parity)
- Direct indexing using bounded constraints
- Logical NOT operator (`!`)