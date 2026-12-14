class Solution {
    public int solve(String word1,String word2,int i,int j,int memo[][]){
        if(i==0) return j;
        if(j==0) return i;
        if(memo[i][j]!=-1) return memo[i][j];
        if(word1.charAt(i-1)==word2.charAt(j-1)){
            return memo[i][j]=0+solve(word1,word2,i-1,j-1,memo);
        }
        else{
            return memo[i][j]=1+Math.min(solve(word1,word2,i-1,j-1,memo),Math.min(solve(word1,word2,i,j-1,memo),solve(word1,word2,i-1,j,memo)));
        }
    }
    public int minDistance(String word1, String word2) {
       int m=word1.length();
       int n=word2.length();
       int memo[][]=new int[m+1][n+1];
       for(int a[]:memo){
        Arrays.fill(a,-1);
       }
       return solve(word1,word2,m,n,memo); 
    }
}