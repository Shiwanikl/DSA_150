class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n+1][n+1];
        //dp store i and prev
        for(int[] row : dp){
            Arrays.fill(row , -1);
        }
        return solve(0 , -1, nums, dp);
        
    }
    public int solve(int i , int prev , int[] nums,int[][] dp){
        int n = nums.length;
        if(i == n){
            return 0;
        }
        if(dp[i][prev+1]!=-1){
            return dp[i][prev+1];
        }
        int take = 0;
        if(prev == -1 || nums[prev] < nums[i]){
            //we have two options now
            //chose ->chnage prev to i as we took the elemnt 
             take = 1 + solve(i+1 , i ,nums,dp );
            int not_take = solve(i+1 , prev , nums,dp);
            dp[i][prev+1] = Math.max(take , not_take);
            return dp[i][prev+1];
        }
        
            //else we definetly cant take it
            dp[i][prev+1]= solve(i+1 , prev , nums,dp);
            return dp[i][prev+1];
    

    }
}