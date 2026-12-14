class Solution {
    public int helper(int val[],int wt[],int W,int n,int memo[][]){
        if(n==0||W==0) return 0;
        if(memo[n][W]!=-1) return memo[n][W];
        if(wt[n-1]<=W){
            int include=val[n-1]+helper(val,wt,W-wt[n-1],n,memo);
            int exclude=helper(val,wt,W,n-1,memo);
            return memo[n][W]=Math.max(include,exclude);
        }
        else{
            return memo[n][W]=helper(val,wt,W,n-1,memo);
        }
    }
    public int knapSack(int val[], int wt[], int capacity) {
        int memo[][]=new int[val.length+1][capacity+1];
        for(int a[]:memo){
            Arrays.fill(a,-1);
        }
        return helper(val,wt,capacity,val.length,memo);
    }
}