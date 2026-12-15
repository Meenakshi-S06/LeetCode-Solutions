class Solution {
    static int[] diff = {1,0,-1,0,1};
    public void bfs(char[][] grid,int start,int end,int[][] visited){
        int R = grid.length;
        int C = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{start,end});
        visited[start][end]=1;
        while(!q.isEmpty()){
            int[] node = q.poll();
            int row = node[0];
            int col = node[1];
            for(int i=0;i<4;i++){
                int drow =row+diff[i];
                int dcol =col+diff[i+1];
                if(drow>=0 && drow<R && dcol>=0 && dcol<C && visited[drow][dcol]==0 && grid[drow][dcol]=='1'){
                    visited[drow][dcol]=1;
                    q.offer(new int[]{drow,dcol});
                }
            }
        }
    }
    public int numIslands(char[][] grid) {
        int R =grid.length;
        int C =grid[0].length;
        int count = 0;
        int[][] visited = new int[R][C];
        for(int i=0;i<R;i++){
            for(int j=0;j<C;j++){
                if(grid[i][j]=='1' && visited[i][j]==0){
                    bfs(grid,i,j,visited);
                    count++;
                }
            }
        }
        return count;
        
    }
}