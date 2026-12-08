class Solution {

    public void dfs(int r,int c,char[][] grid,int[][] vis,int n,int m){
        vis[r][c] = 1;
        int[] delR = {-1,1,0,0};
        int[] delC = {0,0,-1,1};
        for(int i=0;i<4;i++){
            int newR = r+delR[i];
            int newC = c+delC[i];
            if(newC>=0 && newC<m && newR>=0 && newR<n && grid[newR][newC]=='1' && vis[newR][newC]==0){
                dfs(newR,newC,grid,vis,n,m);
            }
        }
    }
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] vis = new int[n][m];
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1' && vis[i][j]==0){
                    count++;
                    dfs(i,j,grid,vis,n,m);
                }
            }
        }
        return count;
    }
}