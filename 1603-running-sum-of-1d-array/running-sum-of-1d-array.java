class Solution {
    public int[] runningSum(int[] nums) {
        int N = nums.length;
        int[] arr = new int[N];
        int sum=nums[0];
        arr[0]=sum;
        for(int i=1;i<N;i++){
            sum=sum+nums[i];
            arr[i]=sum;

        }
        return arr;
        
    }
}