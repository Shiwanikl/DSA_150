class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[n+1][m+1];
        for(int[] row : dp){
            Arrays.fill(row , -1);
        }

        return solve(0,0,m,n,dp);
        
    }
    public int solve(int i , int j , int m , int n,int[][] dp){
        if(i==n-1 && j==m-1){
            return 1 ;
            //only one path available to reach when we are already starting at the destination
        }

       
        //stay inside the grid
        if(i<0 || i>=n ||j<0 ||j>=m){
            return 0;
        }
         if(dp[i][j]!=-1){
            return dp[i][j];
        }
        else{
            dp[i][j] = solve(i,j+1,m,n,dp) + solve(i+1,j,m,n,dp);
            return dp[i][j];
        }
    }
}