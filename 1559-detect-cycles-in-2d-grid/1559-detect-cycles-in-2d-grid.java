class Solution {
    int m,n;
    boolean vis[][];
   int[][] dir = {{1,0}, {0,1}, {-1, 0} , {0,-1}};
    boolean dfs(char[][] grid, int i, int j , int pr , int pc){
         vis[i][j] = true;
         for(int[] d: dir){
            int r = i+d[0];
            int c = j+d[1];
            if(r<0 || r >= m || c >= n || c < 0 || grid[r][c] != grid[i][j]) continue;
            if(r==pr && c==pc) continue;
            if(vis[r][c]) return true;
            if(dfs(grid, r,c,i,j)) return true;
         }
         return false;
    }
    public boolean containsCycle(char[][] grid) {
         m = grid.length;
         n = grid[0].length;
        //boolean cycle = false;
        vis = new boolean[m][n];
        for(int i=0; i < m ;i++){
            for(int j=0; j< n; j++){
                if(!vis[i][j]){
                    if(dfs(grid, i , j ,-1, -1)) return true;
                }
                  
            }
        }
        return false;
    }
}