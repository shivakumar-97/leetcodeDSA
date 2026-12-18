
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

        long totalCost = prefixCost[n];

        // DP array
        long[] dp = new long[n + 1];

        for (int i = 1; i <= n; i++) {

            dp[i] = Long.MAX_VALUE;

            // Try every possible starting position
            for (int j = 0; j < i; j++) {

                long segmentCost = prefixCost[i] - prefixCost[j];

                long currentCost =
                    prefixNums[i] * segmentCost
                    + (long) k * totalCost
                    - (long) k * prefixCost[j];

                long total = dp[j] + currentCost;

                dp[i] = Math.min(dp[i], total);
            }
        }

        return dp[n];
    }
}
