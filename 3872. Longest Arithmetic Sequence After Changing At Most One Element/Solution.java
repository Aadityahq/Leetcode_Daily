class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Calculate arithmetic lengths from left
        left[0] = 1;
        left[1] = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {

                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // Step 2: Calculate arithmetic lengths from right
        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {

                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 2;

        // Step 3: Consider every possible replacement index
        for (int i = 0; i < n; i++) {

            // Case 1: Without any replacement
            ans = Math.max(ans, left[i]);

            // Case 2: Extend the left subarray
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Case 3: Extend the right subarray
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Case 4: Combine left and right subarrays
            if (i > 0 && i < n - 1) {

                int diff = nums[i + 1] - nums[i - 1];

                // Replacement must be an integer
                if (diff % 2 != 0) {
                    continue;
                }

                int d = diff / 2;

                int l = 1;
                int r = 1;

                // Check compatibility with the left side
                if (i >= 2 &&
                    nums[i - 1] - nums[i - 2] == d) {

                    l = left[i - 1];
                }

                // Check compatibility with the right side
                if (i + 2 < n &&
                    nums[i + 2] - nums[i + 1] == d) {

                    r = right[i + 1];
                }

                ans = Math.max(ans, l + 1 + r);
            }
        }

        return ans;
    }
}
