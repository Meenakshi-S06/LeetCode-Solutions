class Solution {
    public int[] numberGame(int[] nums) {
        int N = nums.length;
        int[] ans = new int[N];
        PriorityQueue<Integer> st = new PriorityQueue<>();
        for(int i=0;i<N;i+=2){
            st.offer(nums[i]);
            st.offer(nums[i+1]);
        }
        for(int i=0;i<N;i+=2){
            int num1 = st.poll();
            int num2 = st.poll();
            ans[i]=num2;
            ans[i+1]=num1;
        }
        return ans;
    }
}