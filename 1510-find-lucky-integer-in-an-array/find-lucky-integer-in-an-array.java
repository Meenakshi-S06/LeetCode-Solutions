class Solution {
    public int findLucky(int[] arr) {
        int N = arr.length;
        HashMap<Integer,Integer> st = new HashMap<>();
        for(int i=0;i<N;i++){
            st.put(arr[i],st.getOrDefault(arr[i],0)+1);
        }
        int ans =-1;
        for(Integer s:st.keySet()){
            System.out.println(s + " " + st.get(s));
            if(s.equals(st.get(s))){
                ans=Math.max(ans,s);
            }
        }
        return ans;
    }
}