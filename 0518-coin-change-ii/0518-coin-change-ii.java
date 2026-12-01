class Solution {
    public int change(int amount, int[] coins) {
        if(amount==0) return 1;
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return helper(0,amount,coins,dp);
        
    }

    public int helper(int i,int amount, int[] coins,int[][] dp){
        if(i == coins.length){
            if(amount == 0) return 1;
            else return 0;
        }
        if(dp[i][amount] != -1) return dp[i][amount];
        int skip = helper(i+1,amount,coins,dp);
        if(amount < coins[i]) return dp[i][amount] = skip;
        int pick = helper(i,amount-coins[i],coins,dp);
        return dp[i][amount] = skip + pick;
    }
}