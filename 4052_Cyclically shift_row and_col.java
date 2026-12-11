class Solution {
    public int[][] cyclicShift(int n, int[][] grid, int[] rowShift, int[] colShift) {
        int[][] temp=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                temp[i][j]=grid[i][(j+rowShift[i])%n];
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                grid[j][i]=temp[(j+colShift[i])%n][i];
            }
        }
        return grid;
    }
}
