class Solution {
    public int solve(int []price,int i,int j,int memo[][]){
        if(i==0) return j*price[i];
        if(memo[i+1][j]!=-1) return memo[i+1][j];
        if(i+1<=j){
        int include=price[i]+solve(price,i,j-i-1,memo);
        int exclude=solve(price,i-1,j,memo);
        return memo[i+1][j]=Math.max(include,exclude);
        }
        else{
            return memo[i+1][j]=solve(price,i-1,j,memo);
        }
    }
    public int cutRod(int[] price) {
        int n=price.length;
        int memo[][]=new int[n+1][n+1];
        for(int a[]:memo){
            Arrays.fill(a,-1);
        }
        return solve(price,n-1,n,memo);
    }
}