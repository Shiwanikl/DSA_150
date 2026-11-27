class Solution {

    public long solve(int[][] questions, int i, long[] dp, int n) {

        if (i >= n) {
            return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }

        int points = questions[i][0];
        int brainp = questions[i][1];

        long chose = points + solve(questions, i + brainp + 1, dp, n);

        long skip = solve(questions, i + 1, dp, n);

        dp[i] = Math.max(chose, skip);

        return dp[i];
    }

    public long mostPoints(int[][] questions) {

        int n = questions.length;

        long[] dp = new long[n];
        Arrays.fill(dp, -1);

        return solve(questions, 0, dp, n);
    }
}