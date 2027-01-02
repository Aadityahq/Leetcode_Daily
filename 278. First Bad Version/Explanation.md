# 278. First Bad Version

## Approach — Binary Search

### Intuition

Since every version after the first bad version is also bad, the versions follow a monotonic pattern.

For example, if `n = 5` and `bad = 4`:

| Version | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| Status | Good | Good | Good | Bad | Bad |
| API Result | false | false | false | true | true |

Our goal is to find the **first occurrence of `true`**.

We can use Binary Search to eliminate approximately half of the search space in every iteration, minimizing the number of API calls.

## Java Solution

```java
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}
```

## Step-by-Step Explanation

### 1. Initialize the search space

```java
int left = 1;
int right = n;
```

The first bad version can exist anywhere between version `1` and version `n`.

### 2. Apply Binary Search

```java
while (left < right)
```

Continue searching until both pointers meet.

We use `left < right` because when both pointers become equal, we have already found our answer.

### 3. Calculate the middle version

```java
int mid = left + (right - left) / 2;
```

This calculates the middle version while preventing integer overflow, since `n` can be as large as `2³¹ - 1`.

### 4. Check whether the middle version is bad

```java
if (isBadVersion(mid)) {
    right = mid;
}
```

If the middle version is bad, the first bad version could be either:

- The middle version itself.
- Any version before the middle version.

Therefore, we update `right = mid` to preserve the current candidate.

**Why not `right = mid - 1`?**

Because `mid` itself could be the first bad version, and eliminating it could result in an incorrect answer.

### 5. If the middle version is good

```java
else {
    left = mid + 1;
}
```

If the middle version is good, all previous versions must also be good.

Therefore, the first bad version must exist after `mid`.

We update `left = mid + 1` to eliminate all confirmed good versions and ensure the search progresses.

### 6. Return the answer

```java
return left;
```

When the loop terminates, `left == right`. Both pointers represent the first bad version.

## Dry Run

**Input:** `n = 5, bad = 4`

| Iteration | Left | Right | Mid | isBadVersion(mid) | Update |
|---|---:|---:|---:|---|---|
| 1 | 1 | 5 | 3 | false | `left = 4` |
| 2 | 4 | 5 | 4 | true | `right = 4` |
| End | 4 | 4 | — | — | Return `4` |

**Output:** `4` ✅

## Why This Solution Works

The algorithm always maintains the first bad version within the search range `[left, right]`.

- If `mid` is bad, the answer lies within `[left, mid]`.
- If `mid` is good, the answer lies within `[mid + 1, right]`.

Each iteration strictly reduces the search space while preserving the correct answer. This guarantees termination and prevents an infinite loop.

## Complexity Analysis

- **Time Complexity — O(log n)**  
  The search space is reduced by approximately half in every iteration.

- **Space Complexity — O(1)**  
  Only three integer variables are used, regardless of the input size.

- **Maximum API Calls — 31**  
  Even for the maximum possible input of `2,147,483,647` versions.