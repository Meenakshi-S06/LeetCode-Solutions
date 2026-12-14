class Solution {
    public int distributeCandies(int[] candyType) {
        HashSet<Integer> st = new HashSet<>();
        int N = candyType.length;
        for(int i=0;i<N;i++){
            st.add(candyType[i]);
        }
        int size = st.size();
        int total = N/2;
        if(total ==size){
            return total;
        }
        if(total<size){
            return total;
        }
        return size;

        
    }
}