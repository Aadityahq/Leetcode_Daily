# 319. Bulb Switcher

## Problem

There are n bulbs, initially off. On round i, every i-th bulb is toggled. Return how many bulbs are on after n rounds.

For n = 3, the states are [on, on, on] after round 1, [on, off, on] after round 2, and [on, off, off] after round 3. The answer is 1.

## Key observation

Bulb k is toggled once for each divisor of k. It ends on exactly when it is toggled an odd number of times.

Divisors normally come in pairs: if d divides k, then k / d is also a divisor. The pair has two distinct members unless d = k / d, which happens only when k is a perfect square. Thus only perfect-square bulbs have an odd number of divisors and remain on.

## Approach

Count the perfect squares from 1 through n. They are 1², 2², ..., m², where m is the largest integer with m² <= n. Therefore the answer is floor(sqrt(n)).

In Java, Math.sqrt(n) computes the square root and casting the nonnegative result to int truncates it to the floor. For n = 0 the answer is 0; for n = 10 the on bulbs are 1, 4, and 9, so the answer is 3.

## Complexity

Time: O(1). Space: O(1).