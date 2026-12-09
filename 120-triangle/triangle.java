class Solution {
    public int helper(int memo[][],List<List<Integer>>triangle,int i,int j){
        if(i==triangle.size()-1) return memo[i][j]=triangle.get(i).get(j);
        if(memo[i][j]!=Integer.MAX_VALUE) return memo[i][j];
        int down=helper(memo,triangle,i+1,j);
        int diagdown=helper(memo,triangle,i+1,j+1);
        return memo[i][j]=triangle.get(i).get(j)+Math.min(down,diagdown);
    }
    public int minimumTotal(List<List<Integer>> triangle) {
        int memo[][]=new int[triangle.size()][triangle.size()];
        for(int a[]:memo){
            Arrays.fill(a,Integer.MAX_VALUE);
        }
        return helper(memo,triangle,0,0);
    }
}