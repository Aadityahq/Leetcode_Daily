# **3500. Minimum Cost to Divide Array Into Subarrays**

**Difficulty:** Hard\
**Topics:** Dynamic Programming, Prefix Sum, Array\
**Approach:** Optimized Dynamic Programming + Prefix Sum

## **1. Understanding the problem**

We are given two arrays, `nums` and `cost`, and an integer `k`.

We need to divide the array into one or more contiguous subarrays such that the total cost of all subarrays is minimized.

The cost of the $i^{th}$ subarray starting at index `l` and ending at index `r` is:

$$
(\sum_{j=0}^{r}nums[j]+k\times i) \times \sum_{j=l}^{r}cost[j]
$$

There are three important things to understand:

- The sum of `nums` always starts from index `0`, regardless of where the current subarray starts.
- The sum of `cost` only includes elements belonging to the current subarray.
- The subarray number `i` starts from 1 and increases with every new partition.

Our goal is to find the best possible partition that produces the minimum total cost.

## **2. Understanding through an example**

```
nums = [3, 1, 4]
cost = [4, 6, 6]
k = 1
```

There are four possible ways to divide this array.

| Partition | Calculation | Total |
| --- | --- | ---: |
| [3, 1, 4] | 9 × 16 | 144 |
| [3] [1, 4] | 16 + 120 | 136 |
| **[3, 1] [4]** | **50 + 60** | **110** |
| [3] [1] [4] | 16 + 36 + 66 | 118 |

The optimal division is `[3, 1]` and `[4]`.

**First subarray:**

$$
(3+1+1\times1)\times(4+6)=50
$$

**Second subarray:**

$$
(3+1+4+1\times2)\times6=60
$$

Therefore,

$$
\boxed{50+60=110}
$$

## **3. Brute force approach**

We can try every possible way of dividing the array, calculate the total cost of each division, and return the minimum.

Between every two consecutive elements, we have two choices: either create a partition or do not create a partition.

For an array of size `n`, there are `n - 1` possible partition positions.

- Time Complexity: $O(n\times 2^{n-1})$
- Auxiliary Space Complexity: $O(n)$ using recursion.

Since `n` can be up to 1000, this approach will result in Time Limit Exceeded.

Therefore, we need Dynamic Programming.

## **4. Optimized approach: Dynamic Programming + Prefix Sum**

The main challenge in this problem is the `k * i` term because the cost depends on the number of previously created subarrays.

However, we can mathematically transform this term to eliminate the need to track the subarray number.

### **Step 1: Calculate prefix sums**

We create two prefix sum arrays:

- `prefixNums[i]`: Sum of the first `i` elements of `nums`.
- `prefixCost[i]`: Sum of the first `i` elements of `cost`.

For our example:

| Index      | 0 | 1 | 2  | 3  |
| ---------- | - | - | -- | -- |
| prefixNums | 0 | 3 | 4  | 8  |
| prefixCost | 0 | 4 | 10 | 16 |

Using prefix sums, we can calculate the cost sum of any subarray in constant time.

For a subarray covering indices `j` to `i - 1`:

$$
costSum=prefixCost[i]-prefixCost[j]
$$

### **Step 2: Understand the mathematical trick**

Suppose we divide an array into three subarrays whose cost sums are $C_1,C_2,C_3$.

The contribution of `k` to the total cost is:

$$
kC_1+2kC_2+3kC_3
$$

We can rewrite this as:

$$
k(C_1+C_2+C_3)
$$

$$
+k(C_2+C_3)+k(C_3)
$$

Both expressions are mathematically equivalent.

Every new subarray contributes an additional k multiplied by the remaining cost sum.

This means whenever we start a new subarray at index `j`, we can add:

$$
k\times(prefixCost[n]-prefixCost[j])
$$

Instead of tracking the subarray number, we calculate the contribution of each partition using the remaining suffix cost.

**This is the key observation that reduces the DP from three-dimensional iteration to two nested loops.**

### **Step 3: Define the DP state**

Let:

```
dp[i]
```

Represent the minimum transformed cost of dividing the first `i` elements into valid subarrays.

The transformed cost includes the suffix-cost contribution of every subarray started so far.

Base case:

```
dp[0] = 0;
```

An empty array has zero cost.

### **Step 4: Find the DP transition**

Suppose the last subarray starts at index `j` and ends at index `i - 1`.

The previous elements contribute:

$$
dp[j]
$$

The current subarray's contribution from `nums` is:

$$
prefixNums[i]\times (prefixCost[i]-prefixCost[j])
$$

The contribution from `k` is:

$$
k\times(prefixCost[n]-prefixCost[j])
$$

For each candidate, update the minimum using

    dp[i] = min(dp[i], dp[j] + prefixNums[i] * (prefixCost[i] - prefixCost[j])
                             + k * (prefixCost[n] - prefixCost[j]))

We try every possible starting index `j` for the last subarray and choose the minimum cost.

## **5. Java solution**

```java
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Calculate prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        // Base case
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;

            // Try every possible starting index
            // of the last subarray
            for (int j = 0; j < i; j++) {

                long subarrayCost =
                    prefixNums[i] *
                    (prefixCost[i] - prefixCost[j]);

                long partitionCost =
                    (long) k *
                    (prefixCost[n] - prefixCost[j]);

                long totalCost =
                    dp[j] + subarrayCost + partitionCost;

                dp[i] = Math.min(dp[i], totalCost);
            }
        }

        return dp[n];
    }
}
```

## **6. Step-by-step dry run**

**Input:**

```
nums = [3, 1, 4]
cost = [4, 6, 6]
k = 1
```

Prefix sum arrays:

```
prefixNums = [0, 3, 4, 8]
prefixCost = [0, 4, 10, 16]
```

Initially:

```
dp = [0, INF, INF, INF]
```

### **Iteration 1: i = 1**

For `j = 0`:

```
subarrayCost = 3 * (4 - 0) = 12
partitionCost = 1 * (16 - 0) = 16

dp[1] = 0 + 12 + 16 = 28
```

### **Iteration 2: i = 2**

For `j = 0`:

```
subarrayCost = 4 * (10 - 0) = 40
partitionCost = 1 * (16 - 0) = 16

totalCost = 0 + 40 + 16 = 56
```

For `j = 1`:

```
subarrayCost = 4 * (10 - 4) = 24
partitionCost = 1 * (16 - 4) = 12

totalCost = 28 + 24 + 12 = 64
```

Therefore:

```
dp[2] = min(56, 64) = 56
```

### **Iteration 3: i = 3**

For `j = 0`:

```
totalCost = 0 + 8 * (16 - 0) + 16
          = 144
```

For `j = 1`:

```
totalCost = 28 + 8 * (16 - 4) + 12
          = 136
```

For `j = 2`:

```
totalCost = 56 + 8 * (16 - 10) + 6
          = 110
```

Therefore:

```
dp[3] = min(144, 136, 110)
      = 110
```

Final DP array:

```
dp = [0, 28, 56, 110]
```

**Output: 110**

Notice that intermediate DP values do not necessarily represent the original cost of an isolated prefix because they include future suffix-cost contributions. However, `dp[n]` represents the exact minimum total cost.

## **7. Why does this solution work?**

This solution works because of three fundamental concepts.

**Prefix Sum:** It allows us to calculate the sum of any subarray in $O(1)$ time without repeatedly traversing the array.

**Dynamic Programming:** Every valid division must have a last subarray. By trying every possible starting position of that last subarray and combining it with the optimal previous DP state, we consider every possible division.

**Mathematical Optimization:** By converting the `k * i` contribution into suffix-cost contributions, we remove the dependency on the number of subarrays. This allows us to use a one-dimensional DP array instead of a two-dimensional DP array.

## 8. Why use `long` instead of `int`?

According to the constraints:

```
n <= 1000
nums[i] <= 1000
cost[i] <= 1000
k <= 1000
```

The prefix sums can reach $10^6$.

Multiplying two prefix sum values can produce:

$$
10^6\times10^6=10^{12}
$$

However, the maximum value of Java's `int` is approximately $2.147\times10^9$.

Therefore, using `int` can cause integer overflow. We use `long` to safely store large values.

## **9. Complexity analysis**

| Operation                      | Complexity |
| ------------------------------ | ---------- |
| Building prefix sums           | O(n)       |
| Dynamic programming            | O(n²)      |
| Calculating each subarray cost | O(1)       |
| Total time complexity          | **O(n²)**  |
| Total space complexity         | **O(n)**   |

For `n = 1000`, the nested loops perform only 500,500 DP transitions, which is efficient for the given constraints.

## **10. Approach comparison**

| Approach                                | Time      | Space    |
| --------------------------------------- | --------- | -------- |
| Brute force with recursion              | O(n × 2ⁿ) | O(n)     |
| Traditional DP tracking partition count | O(n³)     | O(n²)    |
| Optimized DP + Prefix Sum               | **O(n²)** | **O(n)** |

## **11. Key takeaways**

- Recognize array partitioning problems as potential Dynamic Programming problems.
- Use prefix sums whenever repeated subarray sum calculations are required.
- Look for mathematical transformations that eliminate unnecessary DP states.
- Use `long` when calculations may exceed the integer range.
- Always consider the constraints before selecting an algorithm.

**The most important learning from this problem is DP state optimization:** instead of explicitly tracking the number of partitions, we mathematically eliminate that dependency and reduce the time complexity from $O(n^3)$ to $O(n^2)$.

The solution is derived from the given constraints and manually verified against Example 1; it has not been executed on the LeetCode judge here.
