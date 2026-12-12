import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;
        long limit = 100000L;

        long first = 0;
        long second = 0;

        for (int num : nums) {
            long abs = Math.abs((long) num);

            if (abs >= first) {
                second = first;
                first = abs;
            } else if (abs > second) {
                second = abs;
            }
        }

        long replaceProduct = limit * first * second;

        long originalProduct = Long.MIN_VALUE;

        if (n >= 4) {
            long option1 = (long) nums[n - 1]
                    * nums[n - 2] * nums[n - 3];

            long option2 = (long) nums[0]
                    * nums[1] * nums[n - 1];

            originalProduct = Math.max(option1, option2);
        }

        return Math.max(replaceProduct, originalProduct);
    }
}