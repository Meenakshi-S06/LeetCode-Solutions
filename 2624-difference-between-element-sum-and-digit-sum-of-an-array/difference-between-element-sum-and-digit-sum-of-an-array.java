class Solution {
    private int sumofnumber(int num){
        int sum =0;
        while(num>0){
            int temp = num%10;
            sum+=temp;
            num/=10;
        }
        return sum;
    }
    public int differenceOfSum(int[] nums) {
        int N =nums.length;
        int sum = 0;
        int digitsum =0;
        for(int i=0;i<N;i++){
            sum+=nums[i];
            if(nums[i]>9){
                digitsum+=sumofnumber(nums[i]);
            }
            else{
                digitsum+=nums[i];
            }
        }
        return Math.abs(sum-digitsum);
        
    }
}