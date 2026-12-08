
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        long left = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        long min = Long.MAX_VALUE;
        int ans = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            left += nums[i];

            long a = left / (i + 1);
            long b = (i == n - 1) ? 0 : (sum - left) / (n - i - 1);

            long diff = Math.abs(a - b);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
