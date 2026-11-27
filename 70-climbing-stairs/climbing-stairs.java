class Solution {

    public int climbStairs(int n, HashMap<Integer, Integer> dp) {

        if (n == 0 || n == 1) {
            return 1;
        }

        if (dp.containsKey(n)) {
            return dp.get(n);
        }

        int a1 = climbStairs(n - 1, dp);
        int a2 = climbStairs(n - 2, dp);

        int ans = a1 + a2;
        dp.put(n, ans);

        return ans;
    }

    public int climbStairs(int n) {
        HashMap<Integer, Integer> dp = new HashMap<>();
        return climbStairs(n, dp);
    }
}