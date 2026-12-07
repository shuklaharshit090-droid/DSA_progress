class Solution {
    public int helper(int[][] obstacleGrid,int i,int j,int m,int n,int memo[][]){
        if(i==m && j==n) return memo[i][j]=1;
        if( i<0 || j<0 || i>m || j>n || obstacleGrid[i][j]==1) return 0;
        if(memo[i][j]!=-1) return memo[i][j];
        return memo[i][j]=helper(obstacleGrid,i+1,j,m,n,memo)+helper(obstacleGrid,i,j+1,m,n,memo);
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m=obstacleGrid.length;
        int n=obstacleGrid[0].length;
        if(obstacleGrid[m-1][n-1]==1) return 0;
        int memo[][]=new int[m][n];
        for(int []arr:memo){
            Arrays.fill(arr,-1);
        } 
         return helper(obstacleGrid,0,0,m-1,n-1,memo);
    }
}