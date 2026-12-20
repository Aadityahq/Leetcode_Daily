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
