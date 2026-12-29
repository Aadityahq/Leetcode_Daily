# 3530. Maximum Profit from Valid Topological Order in DAG

Given a DAG and a score for each node, choose a topological order that maximizes the sum of score multiplied by the node's 1-based position.

## Approach: Bitmask Dynamic Programming

For each node, store the bitmask of its direct predecessors. Let `dp[mask]` be the maximum profit of a valid ordering of exactly the nodes in `mask`, or -1 if that set is unreachable. Start with `dp[0] = 0`.

For every reachable mask, append each node not in the mask whose predecessors are all in it. Its position is `bitCount(mask) + 1`; update the new mask with the best profit. The answer is `dp[(1 << n) - 1]`.

## Why It Works

Every transition appends a node only after all of its predecessors, so it preserves a valid topological order. Conversely, every valid order can be built by these transitions one node at a time. For a fixed mask, all future choices and positions depend only on that mask, so retaining the maximum profit for it cannot discard a better completion. Thus the full-mask value is optimal.

## Example

For `n = 3`, `edges = [[0,1],[0,2]]`, and `score = [1,6,3]`, the order `[0,2,1]` gives `1*1 + 3*2 + 6*3 = 25`.

## Complexity

**Time:** O(edges.length + n \* 2^n). Each mask checks up to n nodes.
**Space:** O(n + 2^n) for predecessor masks and the DP array.

See [Solution.java](Solution.java) for the implementation.
