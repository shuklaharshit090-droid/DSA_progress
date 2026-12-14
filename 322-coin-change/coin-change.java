class Solution {
    public int solve(int []coins,int amount,int n,int memo[][])
    {
        if(n==0) return 100000;
        if(amount==0) return 0;
        if(memo[n][amount]!=-1) return memo[n][amount];
        if(coins[n-1]<=amount){
            int include=1+solve(coins,amount-coins[n-1],n,memo);
            int exclude=solve(coins,amount,n-1,memo);
            return memo[n][amount]=Math.min(include,exclude);
        }
        else{
            return memo[n][amount]=solve(coins,amount,n-1,memo);
        }
    }
    public int coinChange(int[] coins, int amount) {
        int memo[][]=new int[coins.length+1][amount+1];
        for(int a[]:memo){
            Arrays.fill(a,-1);
        }
       return solve(coins,amount,coins.length,memo)==100000?-1:solve(coins,amount,coins.length,memo); 
    }
}