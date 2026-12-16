/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public void preorder(TreeNode node,List<Integer>st){
        if(node==null){
            st.add(10000);
            return;
        }
        st.add(node.val);
        preorder(node.left,st);
        preorder(node.right,st);
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        List<Integer> tree1 = new ArrayList<>();
        List<Integer> tree2 = new ArrayList<>();
        preorder(p,tree1);
        preorder(q,tree2);
        int size = tree1.size();
        int size1 = tree2.size();
        if(size!=size1){
            return false;
        }
        for(int i=0;i<size;i++){
            if(!tree1.get(i).equals(tree2.get(i))){
                return false;
            }
        }
        return true;

    }
}