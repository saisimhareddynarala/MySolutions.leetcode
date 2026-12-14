class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int cnt = 0;
        int dir[][] = {{-1,0} , {1,0}, {0,-1}, {0,1}};
        Queue<int[]> q = new LinkedList<>();

        for(int i = 0 ; i < m ; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j]=='1'){
                    cnt++;
                    // dfs(grid,i,j);
                    grid[i][j] = '0';
                    q.add(new int[]{i,j});
                    while(!q.isEmpty()){
                        int[] cur = q.poll();
                        for(int[] d: dir){
                            int r = cur[0] + d[0];
                            int c = cur[1] + d[1];
                            if(r >= 0 && c >= 0 && r < m && c < n && grid[r][c]=='1'){
                                q.add(new int[]{r,c});
                                grid[r][c]='0';
                            }
                        }
                    }
                }
            }
        }
        return cnt;
    }
    // void dfs(char[][] grid, int i, int j){
    //     if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == '0'){
    //         return;
    //     }
    //     grid[i][j] = '0';
    //     dfs(grid,i-1,j);
    //     dfs(grid,i,j+1);
    //     dfs(grid,i+1,j);
    //     dfs(grid,i,j-1);
    // }
}