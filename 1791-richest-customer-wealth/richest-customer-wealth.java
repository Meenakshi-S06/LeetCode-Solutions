class Solution {
    public int maximumWealth(int[][] accounts) {
        int R = accounts.length;
        int C = accounts[0].length;
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<R;i++){
            int sum = 0;
            for(int j=0;j<C;j++){
                sum+=accounts[i][j];
            }
            maxsum=Math.max(maxsum,sum);
        }
        return maxsum;
        
    }
}