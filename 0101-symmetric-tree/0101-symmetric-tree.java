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
    public void invert(TreeNode root){
        if(root==null) return;
        if(root.left==null && root.right==null) return;
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        invert(root.left);
        invert(root.right);
    }
    public boolean same(TreeNode p , TreeNode q){
        if(p==null && q==null) return true;
        if(p==null || q==null) return false;
        if(p.val!=q.val) return false;
        if(same(p.left,q.left)==false) return false;
        if(same(p.right,q.right)==false) return false;
        return true;


        
    }


    public boolean isSymmetric(TreeNode root) {
        if(root.right==null&&root.left==null) return true;
        if(root.right==null) return false;
        invert(root.right);
        return same(root.left , root.right);
    }
}