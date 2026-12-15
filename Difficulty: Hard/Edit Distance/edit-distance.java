class Solution {
    public int solve(String s1,String s2,int i,int j,int memo[][]){
        if(i==0) return j;
        if(j==0) return i;
        if(memo[i][j]!=-1) return memo[i][j];
        if(s1.charAt(i-1)==s2.charAt(j-1)){
            return memo[i][j]=0+solve(s1,s2,i-1,j-1,memo);
        }
        else{
            return memo[i][j]=1+Math.min(solve(s1,s2,i,j-1,memo),Math.min(solve(s1,s2,i-1,j-1,memo),solve(s1,s2,i-1,j,memo)));
        }
    }
    public int editDistance(String s1, String s2) {
        int m=s1.length();
        int n=s2.length();
        int memo[][]=new int[m+1][n+1];
        for(int a[]:memo){
            Arrays.fill(a,-1);
        }
        return solve(s1,s2,m,n,memo);
    }
}