
class Solution {
    public int maxProfit(int[] prices) {

        int n = prices.length;
        int[][] dp = new int[n+1][3];

        for(int i = n-1; i >= 0; i--) {

            for(int trans = 1; trans <= 2; trans++) {

                if(trans == 2) {

                    int buy = dp[i+1][trans-1] - prices[i];
                    int nowork = dp[i+1][trans];

                    dp[i][trans] = Math.max(buy, nowork);
                }
                else {

                    int sell = dp[i+1][trans-1] + prices[i];
                    int nowork = dp[i+1][trans];

                    dp[i][trans] = Math.max(sell, nowork);
                }
            }
        }

        return dp[0][2];
    }
}
