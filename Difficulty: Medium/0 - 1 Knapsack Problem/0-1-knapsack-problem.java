class Solution {
    public int helper(int W,int val[],int wt[],int n,int memo[][]){
        if(n==0||W==0) return 0;
        if(memo[n][W]!=-1) return memo[n][W];
        if(wt[n-1]<=W){
            int include=val[n-1]+helper(W-wt[n-1],val,wt,n-1,memo);
            int exclude=helper(W,val,wt,n-1,memo);
            return memo[n][W]=Math.max(include,exclude);
        }
        else{
            return memo[n][W]=helper(W,val,wt,n-1,memo);
        }
    }
    public int knapsack(int W, int val[], int wt[]) {
        int memo[][]=new int[val.length+1][W+1];
        for(int a[]:memo){
            Arrays.fill(a,-1);
        }
       return helper(W,val,wt,wt.length,memo);
    }
}
