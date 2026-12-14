class Solution {
    public int cutRod(int[] price) {
      int n=price.length;
      int dp[][]=new int[n][n+1];
      for(int j=1;j<=n;j++)
      {
          dp[0][j]=j*price[0];
      }
      for(int i=1;i<n;i++)
      {
          for(int j=1;j<=n;j++){
              if(i+1<=j){
                  int include=price[i]+dp[i][j-i-1];
                  int exclude=dp[i-1][j];
                  dp[i][j]=Math.max(include,exclude);
              }
              else{
                  dp[i][j]=dp[i-1][j];
              }
          }
      }
      return dp[n-1][n];
    }
}