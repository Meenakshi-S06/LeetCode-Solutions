class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int N = nums.length;
        int[] ans = new int[N];
        for(int i=0;i<N;i++){
            int cnt =0;
            for(int j=0;j<N;j++){
                if(i!=j){
                    if(nums[j]<nums[i]){
                        cnt++;
                    }
                }
            }
            ans[i]=cnt;

        }
        return ans;
        
    }
}