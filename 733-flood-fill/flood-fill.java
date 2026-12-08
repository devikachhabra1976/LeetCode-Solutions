class Solution {
    public void dfs(int r,int c,int[][] ans,int[][] image,int color,int ini){
        ans[r][c] = color;
        int n = image.length;
        int m = image[0].length;
        int[] delR = {-1,1,0,0};
        int[] delC = {0,0,-1,1};
        for(int i= 0;i<4;i++){
            int nR = r+delR[i];
            int nC = c+delC[i];
            if(nR>=0 && nR<n && nC>=0 && nC<m && image[nR][nC]==ini && ans[nR][nC]!=color){
                dfs(nR,nC,ans,image,color,ini);
            }
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int ini = image[sr][sc];
        int[][] ans = image;
        
        dfs(sr,sc,ans,image,color,ini);
        return ans;
    }
}