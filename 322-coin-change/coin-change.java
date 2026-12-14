class Solution {
    public int coinChange(int[] coins, int amount) {
        int m=coins.length;
        int dp[][]=new int[m+1][amount+1];
        for(int i=0;i<=m;i++){
            dp[i][0]=0;
        }
        for(int j=1;j<=amount;j++)
        {
            dp[0][j]=100000;
        }
        for(int i=1;i<=m;i++)
        {
            for(int j=1;j<=amount;j++)
            {
                if(coins[i-1]<=j){
                    int include=1+dp[i][j-coins[i-1]];
                    int exclude=dp[i-1][j];
                    dp[i][j]=Math.min(include,exclude);
                }
                else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[m][amount]==100000?-1:dp[m][amount];
    }
}