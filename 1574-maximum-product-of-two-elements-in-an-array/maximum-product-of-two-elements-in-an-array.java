class Solution {
    public int maxProduct(int[] nums) {
        int N = nums.length;
        Arrays.sort(nums);
        int first = nums[N-1];
        int second = nums[N-2];
        return (first-1)*(second-1);
        
    }
}