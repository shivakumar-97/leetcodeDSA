
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int[] diff = new int[n - 1];

        // Calculate differences
        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        int[] left = new int[n - 1];
        int[] right = new int[n - 1];

        // Consecutive equal differences from left to right
        left[0] = 1;

        for (int i = 1; i < n - 1; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Consecutive equal differences from right to left
        right[n - 2] = 1;

        for (int i = n - 3; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Longest arithmetic subarray without replacement
        int maxLen = 1;

        for (int i = 0; i < n - 1; i++) {
            maxLen = Math.max(maxLen, left[i] + 1);
        }

        // We can extend an existing arithmetic subarray by one
        int ans = Math.min(n, maxLen + 1);

        // Try replacing every middle element
        for (int i = 1; i < n - 1; i++) {

            int sum = nums[i - 1] + nums[i + 1];

            // Replacement must be an integer
            if (sum % 2 != 0) {
                continue;
            }

            int d = (nums[i + 1] - nums[i - 1]) / 2;

            int l = 1;
            int r = 1;

            // Extend the arithmetic sequence towards the left
            if (i >= 2 && diff[i - 2] == d) {
                l = left[i - 2] + 1;
            }

            // Extend the arithmetic sequence towards the right
            if (i + 2 < n && diff[i + 1] == d) {
                r = right[i + 1] + 1;
            }

            ans = Math.max(ans, l + 1 + r);
        }

        return ans;
    }
}
