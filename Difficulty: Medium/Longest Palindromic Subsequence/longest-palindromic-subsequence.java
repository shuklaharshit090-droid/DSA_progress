class Solution {
    public int helper(String s,String str,int i,int j,int memo[][]){
        if(i==0||j==0) return 0;
        if(memo[i][j]!=-1) return memo[i][j];
        if(s.charAt(i-1)==str.charAt(j-1)){
            return memo[i][j]=1+helper(s,str,i-1,j-1,memo);
        }
        else{
            return memo[i][j]=Math.max(helper(s,str,i,j-1,memo),helper(s,str,i-1,j,memo));
        }
    }
    public int longestPalinSubseq(String s) {
      int n=s.length();
      String str="";
      for(int i=0;i<n;i++)
      {
          str=s.charAt(i)+str ;
      }
      int memo[][]=new int[n+1][n+1];
      for(int a[]:memo){
          Arrays.fill(a,-1);
      }
      return helper(s,str,n,n,memo);
    }
}