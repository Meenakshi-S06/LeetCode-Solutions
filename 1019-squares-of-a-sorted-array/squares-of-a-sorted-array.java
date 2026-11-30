class Solution {
    public int[] sortedSquares(int[] nums) {
        int N = nums.length;
        int[] ans = new int[N];
        for(int i=0;i<N;i++){
            int sqr = Math.abs(nums[i]);
            ans[i]=sqr*sqr;
        }
        Arrays.sort(ans);
        return ans;
    }
}