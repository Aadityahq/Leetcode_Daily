# 3964. Minimum Lights to Illuminate a Road

**Difficulty:** Medium
**Problem:** [LeetCode 3964](https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/)

## Problem Summary

The road has positions 0 through n - 1. When lights[i] = v > 0, a bulb at i illuminates [i - v, i + v], clipped to the road. A zero means there is no working bulb at that position.

An additional bulb at j illuminates j - 1 through j + 1, clipped to the road. Find the minimum number needed to make every position visible.

## Approach: Difference Array + Greedy

Mark existing coverage with a difference array of length n + 1. For each working bulb, increment diff[left] and decrement diff[right + 1]. The prefix sum at each position gives the number of existing bulbs illuminating it.

Scan from left to right. Keep active, the prefix sum of diff, and coveredUntil, the furthest position illuminated by the last added bulb.

If active is zero and i is beyond coveredUntil, i is the first position not yet visible. Add a bulb at min(i + 1, n - 1). It covers i and reaches as far right as possible, so set coveredUntil to i + 2. This may exceed the last index, which is harmless because the scan stops at n - 1.

## Why the Greedy Choice Works

Any additional bulb covering the first uncovered position i must have its center at i - 1, i, or i + 1, subject to road boundaries. The rightmost valid center covers i and reaches at least as far right as any other choice.

Positions before i are already covered. Replacing a bulb that covers i with the rightmost valid choice cannot leave any position from i onward less well covered. Thus an optimal solution can make the same choice. Repeating this exchange at every first uncovered position proves that the greedy count is minimal.

## Example

For lights = [0, 0, 1, 0, 0, 0, 0], the existing bulb at index 2 covers indices 1 through 3.

Index 0 is the first uncovered position, so add a bulb at index 1. The next uncovered position is 4; add a bulb at index 5, covering 4 through 6. The answer is 2.

## Complexity

**Time:** O(n), for marking ranges and scanning the road.
**Space:** O(n), for the difference array.

See [Solution.java](Solution.java) for the implementation.
