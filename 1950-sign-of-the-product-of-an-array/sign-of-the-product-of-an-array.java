class Solution {
    public int arraySign(int[] nums) {
        int N = nums.length;
        long cnt=0;
        for(int i=0;i<N;i++){
            if(nums[i]==0){
                return 0;
            }
            if(nums[i]<0){
                cnt++;
            }
           
        }
       
        if(cnt%2!=0){
            return -1;
        }
        return 1;
        
    }
}