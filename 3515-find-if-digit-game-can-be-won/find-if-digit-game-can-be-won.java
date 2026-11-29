class Solution {
    public boolean canAliceWin(int[] nums) {
        int N = nums.length;
        int singlesum =0;
        int doublesum =0;
        for(int i=0;i<N;i++){
            if(nums[i]<10){
                singlesum+=nums[i];
            }
            else{
                doublesum+=nums[i];
            }

        }
        if(singlesum>doublesum||doublesum>singlesum){
            return true;
        }
        
        return false;
    }
}