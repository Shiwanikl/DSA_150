class Solution {

    public int rob(int[] nums) {

        int n = nums.length;

        if(n == 1) return nums[0];

        int[][] dp = new int[n][2];

        for(int[] row : dp)
            Arrays.fill(row, -1);

        // Case 1: Rob from 0 to n-2 (exclude last)
        int first = rob(nums, n-2, 1, 0, dp);

        // Reset dp for second case
        for(int[] row : dp)
            Arrays.fill(row, -1);

        // Case 2: Rob from 1 to n-1 (exclude first)
        int second = rob(nums, n-1, 1, 1, dp);

        return Math.max(first, second);
    }

    public int rob(int[] nums, int n, int freew, int i, int[][] dp) {

        if(i > n) {
            return 0;
        }

        if(dp[i][freew] != -1) {
            return dp[i][freew];
        }

        if(freew == 0) {
            return dp[i][freew] = rob(nums, n, 1, i+1, dp);
        }

        int skip = rob(nums, n, 1, i+1, dp);

        int take = nums[i] + rob(nums, n, 0, i+1, dp);

        int ans = Math.max(skip, take);

        return dp[i][freew] = ans;
    }
}