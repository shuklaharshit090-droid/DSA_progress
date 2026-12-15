class Solution {
    public int solve(String s,int i,int j,int memo[][]){
        if(i>=j) return memo[i][j]=j-i+1;
        if(memo[i][j]!=-1) return memo[i][j];
        if(s.charAt(i)==s.charAt(j)){
            return memo[i][j]=2+solve(s,i+1,j-1,memo);
        }
        else{
            return memo[i][j]=Math.max(solve(s,i+1,j,memo),solve(s,i,j-1,memo));
        }
    }
    public int longestPalindromeSubseq(String s) {
        int n=s.length();
        int memo[][]=new int[n+1][n+1];
        for(int a[]:memo){
            Arrays.fill(a,-1);
        }
        return solve(s,0,n-1,memo);
    }
}