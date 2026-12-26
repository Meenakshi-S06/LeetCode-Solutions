class Solution {
    public int rob(int[] nums) {
        int N = nums.length;
        int[] dp= new int[N+1];
        if(N==1){
            return nums[0];
        }
        dp[0]=nums[0];
        dp[1]=Math.max(nums[1],nums[0]);
        for(int i=2;i<N;i++){
            dp[i]=Math.max(nums[i]+dp[i-2],dp[i-1]);
        }
        return dp[N-1];

        
        
    }
}