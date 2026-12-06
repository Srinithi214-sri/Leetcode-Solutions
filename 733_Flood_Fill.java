class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc]==color){
            return image;
        }
        boolean[][] vis=new boolean[image.length][image[0].length];
        solve(image,sr,sc,color,vis,image[sr][sc]);
        return image;
    }
    public void solve(int[][] image,int sr,int sc,int color,boolean[][] vis,int org){
        if(sc<0||sr<0||sc>=image[0].length||sr>=image.length||vis[sr][sc]==true||image[sr][sc]!=org) return;
        vis[sr][sc]=true;
        image[sr][sc]=color;
        solve(image,sr,sc-1,color,vis,org);
        solve(image,sr,sc+1,color,vis,org);
        solve(image,sr-1,sc,color,vis,org);
        solve(image,sr+1,sc,color,vis,org);
    }
}
