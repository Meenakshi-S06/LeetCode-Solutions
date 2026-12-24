class Solution {
    public int numIdenticalPairs(int[] nums) {
        int N = nums.length;
        int cnt=0;
        for(int i=0;i<N;i++){
            for(int j=i+1;j<N;j++){
                if(nums[i]==nums[j]){
                    cnt++;
                }
            }
        }
        return cnt;
        
    }
}