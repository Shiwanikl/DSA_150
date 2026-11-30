/*class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        int n = nums.length;
        for(int i = 0 ; i<n;i++){
            sum = sum + nums[i];
        }
        if(sum%2!=0){
            return false;
        }
        else{
            int s1 = sum/2;
            //check if any subset having this sum 
            solve(nums,dp , s1);


        }
    }

    public boolean solve(int[] nums , int[]dp, int s1, int i){
        int[] dp = new dp[n+1];
        if(nums[i]>s1){
            return solve(nums , dp , s1 , i+1);
        }
        int take = solve(nums , dp , s1-nums[i],i+1);
        int nottake = solve(nums , dp , s1 , i+1);
        boolean ans = take || nottake;



    }
} */

class Solution {

    public boolean canPartition(int[] nums) {
        int sum = 0;
        int n = nums.length;

        for(int i = 0; i < n; i++){
            sum = sum + nums[i];
        }

        if(sum % 2 != 0){
            return false;
        }

        int s1 = sum / 2;

        int[][] dp = new int[n][s1 + 1];

        for(int i = 0; i < n; i++){
            Arrays.fill(dp[i], -1);
        }

        return solve(nums, dp, s1, 0);
    }

    public boolean solve(int[] nums, int[][] dp, int s1, int i){

        if(s1 == 0){
            return true;
        }

        if(i >= nums.length || s1 < 0){
            return false;
        }

        if(dp[i][s1] != -1){
            return dp[i][s1] == 1;
        }

        boolean take = false;

        if(nums[i] <= s1){
            take = solve(nums, dp, s1 - nums[i], i + 1);
        }

        boolean nottake = solve(nums, dp, s1, i + 1);

        boolean ans = take || nottake;

        dp[i][s1] = ans ? 1 : 0;

        return ans;
    }
}
