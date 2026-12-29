class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prerequisites = new int[n];
        for (int[] edge : edges) {
            prerequisites[edge[1]] |= 1 << edge[0];
        }
        int limit = 1 << n;
        int[] dp = new int[limit];
        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < limit; mask++)
            for (int v = 0; v < n; v++)
                if (dp[mask] >= 0 && (mask & (1 << v)) == 0 && (mask & prerequisites[v]) == prerequisites[v])
                    dp[mask | (1 << v)] = Math.max(dp[mask | (1 << v)], dp[mask] + (Integer.bitCount(mask) + 1) * score[v]);
        return dp[limit - 1];
    }
}