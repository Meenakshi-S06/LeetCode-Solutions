class Solution {
    int[] dr = {-1,-1,-1,0,0,1,1,1};
    int[] dc = {-1,0,1,-1,1,-1,0,1};
    public int shortestPathBinaryMatrix(int[][] grid) {
        int R = grid.length;
        int C = grid[0].length;
        if(grid[0][0]==1||grid[R-1][C-1]==1){
            return -1;
        }
        int distance =0;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0,0,distance});
        int[][] visited = new int[R][C];
        visited[0][0]=1;
        while(!q.isEmpty()){
            int[] node = q.poll();
            int r = node[0];
            int c= node[1];
            int dist = node[2];
            if(r==R-1 && c==C-1){
                return dist+1;
            }
            for(int i=0;i<8;i++){
                int row = r+dr[i];
                int col = c+dc[i];
                if(row>=0 && row<R && col>=0 && col<C && grid[row][col]==0 && visited[row][col]==0){
                    visited[row][col]=1;
                    q.offer(new int[]{row,col,dist+1});
                }
            }

        }
        return -1;
        
    }
}