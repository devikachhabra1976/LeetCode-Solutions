class Solution {
    public void dfs(int r,int c,char[][] grid,int[][] vis,int n,int m){
        vis[r][c] = 1;
        int[] delRow = {-1,1,0,0};
        int[] delCol = {0,0,-1,1};
        for(int i=0;i<4;i++){
            int newRow = r+delRow[i];
            int newCol = c+delCol[i];
            if(newRow>=0 && newRow<n && newCol>=0 && newCol<m && grid[newRow][newCol]=='1' && vis[newRow][newCol]==0){
                dfs(newRow,newCol,grid,vis,n,m);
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
                if(grid[i][j] == '1' && vis[i][j]==0){
                    count++;
                    dfs(i,j,grid,vis,n,m);
                }
            }
        }
        return count;
    }
}