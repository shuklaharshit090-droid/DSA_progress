class Solution {
    public int solve(String text1,String text2,int i,int j,int memo[][]){
        if(i==0||j==0) return 0;
        if(memo[i][j]!=-1) return memo[i][j];
        if(text1.charAt(i-1)==text2.charAt(j-1)) return memo[i][j]=1+solve(text1,text2,i-1,j-1,memo);
        else return  memo[i][j]=Math.max(solve(text1,text2,i-1,j,memo),solve(text1,text2,i,j-1,memo));
    }
    public int longestCommonSubsequence(String text1, String text2) {
       int m=text1.length();
       int n=text2.length();
       int memo[][]=new int[m+1][n+1];
       for(int a[]:memo){
        Arrays.fill(a,-1);
       }
       return solve(text1,text2,m,n,memo); 
    }
}