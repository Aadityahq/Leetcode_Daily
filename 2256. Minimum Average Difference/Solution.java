class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long totalSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;

        int ans = 0;

        for (int i = 0; i < n; i++) {

            // Calculate left sum
            leftSum += nums[i];

            // Calculate left average
            long leftAvg = leftSum / (i + 1);

            // Calculate right sum
            long rightSum = totalSum - leftSum;

            // Calculate right average
            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = rightSum / (n - i - 1);
            }

            // Calculate absolute difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Update minimum difference
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}