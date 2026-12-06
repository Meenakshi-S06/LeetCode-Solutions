class Solution {
    public int minPathSum(int[][] grid) {
        int R = grid.length;
        int C = grid[0].length;
        int[][] dp = new int[R+1][C+1];
        for(int i=0;i<=C;i++){
            dp[0][i]=Integer.MAX_VALUE;
        }
        for(int i=0;i<=R;i++){
            dp[i][0]=Integer.MAX_VALUE;
        }
        for(int i=0;i<=R;i++){
            for(int j=0;j<=C;j++){
                System.out.print(dp[i][j]+" ");

            }
            System.out.println();
        }
        for(int i=1;i<=R;i++){
            for(int j=1;j<=C;j++){
                if(i==1 && j==1){
                    dp[i][j]=grid[0][0];
                    System.out.println(dp[i][j]+" "+grid[i-1][j-1]);
                }
                else{
                    dp[i][j]=grid[i-1][j-1]+Math.min(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[R][C];
        
    }
}