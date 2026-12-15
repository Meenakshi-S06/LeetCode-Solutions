class Solution {
    static int [] diff = {-1,0,1,0,-1};
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int R = image.length;
        int C = image[0].length;
        int[][] visited = new int[R][C];
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{sr,sc});
        int original = image[sr][sc];
        image[sr][sc]=color;
        visited[sr][sc]=1;       
        while(!q.isEmpty()){
            int[] node = q.poll();
            int currrow = node[0];
            int currcol = node[1];
            for(int i=0;i<4;i++){
                int row = currrow+diff[i];
                int col=currcol+diff[i+1];
                if(row>=0 && row<R && col>=0 && col<C && visited[row][col]==0 && image[row][col]==original){
                    visited[row][col]=1;
                    image[row][col]=color;
                    q.offer(new int[]{row,col});
                }
                
            }
            
        }
        return image;
        
    }
}