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
    public int check(TreeNode root){
        if(root==null){
            return 0;
        }
        int rl = check(root.left);
        int rh = check(root.right);
        if(rl==-1 || rh==-1){
            return -1;
        }
        if(Math.abs(rh-rl)>1){
            return -1;
        }
        return Math.max(rl,rh)+1;

    }
    public boolean isBalanced(TreeNode root) {
        int result =check(root);
        if(result==-1){
            return false;
        }
        return true;
        
    }
}