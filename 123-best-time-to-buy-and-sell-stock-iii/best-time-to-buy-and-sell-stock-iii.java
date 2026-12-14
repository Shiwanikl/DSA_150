class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n+1][5];
        for(int [] row : dp){
            Arrays.fill(row , -1);
        }
        return solve(prices , 0 , 4,dp);
    }
    public int solve(int[] prices , int i , int trans, int[][] dp){
        int n = prices.length;
        if(i==n){
            return 0;
        }
        if(trans == 0){
            return 0;
        }
        if(dp[i][trans]!=-1){
            return dp[i][trans];
        }
        if(trans% 2 == 0){
            //we havent done any transcation
            //we must buy first
            int buy = solve(prices , i+1 ,trans-1,dp) - prices[i];
            int nowork = solve(prices , i+1 , trans,dp );
            dp[i][trans] = Math.max(buy , nowork);
            return dp[i][trans];
        }
        else{
            //trans == 1 we can only sell now 
            // or we can do nothing
            int sell = solve(prices , i+1,trans-1,dp) + prices[i];
            int nowork = solve(prices , i+1 , trans,dp);
            dp[i][trans] = Math.max(sell , nowork);
            return dp[i][trans];
        }
       

    }
}