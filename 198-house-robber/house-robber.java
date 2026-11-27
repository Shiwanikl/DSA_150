class Solution {

    public int solve(int[] nums , int free , int i , int n, int[][]dp){
        //base case 
         //n = nums.length();
         int rob=0;
        if(i>=n){
            return 0 ;
            // no more house to rob
        }
        if(dp[i][free]!=-1){
            return dp[i][free];
        }
        if(free == 1){
         rob =nums[i]+solve(nums , 0 , i+1 , n , dp);

        }
        //int rob = nums[i] + solve(nums , 0 , i+1 , n,dp);
        int skip = solve(nums, 1 , i+1 , n,dp);
        dp[i][free] = Math.max(rob , skip);
        return dp[i][free];
    }

    public int rob(int[] nums) {
        int n = nums.length;
       // fine for 1 d but complicated for 2d HashMap<Integer , Integer> dp = new HashMap<>();
        int[][] dp = new int[n][2];
        for(int i = 0;i<n;i++){
            Arrays.fill(dp[i] , -1);
        }
        return solve(nums , 1 , 0, n,dp);
        
    }
}