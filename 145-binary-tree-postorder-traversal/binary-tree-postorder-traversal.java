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
    public void postordered(TreeNode node,List<Integer> st){
        if(node==null){
            return;
        }
        postordered(node.left,st);
        postordered(node.right,st);
        st.add(node.val);
    }
    public List<Integer> postorderTraversal(TreeNode root) {
        TreeNode  node = root;
        List<Integer> post = new ArrayList<>();
        postordered(node,post);
        return post;
        
    }
}