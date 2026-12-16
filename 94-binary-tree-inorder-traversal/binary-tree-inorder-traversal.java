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
    public void inordered(TreeNode node,ArrayList<Integer> st){
        if(node==null){
            return;
        }
        inordered(node.left,st);
        st.add(node.val);
        inordered(node.right,st);
    }
    public List<Integer> inorderTraversal(TreeNode root) {
        ArrayList<Integer> inorder = new ArrayList<>();
        TreeNode node = root;
        inordered(root,inorder);
        return inorder;
        
    }
}