class Solution {
    private void swap(int start,int end,int[] nums){
        int temp = nums[start];
        nums[start]=nums[end];
        nums[end]=temp;
    }
    public void sortColors(int[] nums) {
        int N = nums.length;
        int low =0;
        int mid=0;
        int high=N-1;
        while(mid<=high){
            if(nums[mid]==0){
                swap(low,mid,nums);
                low++;
                mid++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else{
                swap(mid,high,nums);
                high--;
            }
        }
        
    }
}