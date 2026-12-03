class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int[][] sol=new int[matrix.length][matrix.length];
        for(int[] r:sol){
            Arrays.fill(r,Integer.MAX_VALUE);
        }
        int min=Integer.MAX_VALUE;
        for(int i=0;i<matrix.length;i++){
            min=Math.min(min,dfs(matrix,0,i,sol));
        }
        return min;
    }
    public int dfs(int[][] matrix,int x,int y,int[][] sol){
        if(y<0||y>=matrix.length){
            return Integer.MAX_VALUE;
        }
       
        if(x==matrix.length-1){
            return matrix[x][y];
         }
         if (sol[x][y] != Integer.MAX_VALUE) {
            return sol[x][y];
        }
        int left = dfs(matrix, x+ 1, y - 1, sol);
        int down = dfs(matrix, x + 1, y, sol);
        int right = dfs(matrix, x + 1, y + 1, sol);
       
       int best=Math.min(left,(Math.min(down,right)));
       sol[x][y]=matrix[x][y]+best;
       return sol[x][y];
    }
}
