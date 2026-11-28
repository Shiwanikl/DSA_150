
class Solution {

    public int integerBreak(int n) {

        int[] dp = new int[n+1];

        Arrays.fill(dp, -1);

        return solve(n, dp);
    }

    public int solve(int n, int[] dp) {

        if(n == 1) {
            return 1;
        }

        if(dp[n] != -1) {
            return dp[n];
        }

        int ans = 0;

        for(int i = 1; i < n; i++) {

            int notBreak = i * (n-i);

            int breakFurther = i * solve(n-i, dp);

            ans = Math.max(ans, Math.max(notBreak, breakFurther));
        }

        return dp[n] = ans;
    }
}
