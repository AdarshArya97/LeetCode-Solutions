/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public boolean isPresent(TreeNode root,TreeNode p){
        if(root==p) return true;
        if(root==null) return false;
        return isPresent(root.left,p)||isPresent(root.right,p);
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(p==root || q ==root) return root;
        //does p lie in subtree
        boolean pLst = isPresent(root.left,p);
        boolean qLst = isPresent(root.left,q);
        
        if(pLst==true && qLst == true) return lowestCommonAncestor(root.left , p,q);
        if(pLst==false && qLst == false) return lowestCommonAncestor(root.right , p,q);
        else return root;
        

        
    }
}