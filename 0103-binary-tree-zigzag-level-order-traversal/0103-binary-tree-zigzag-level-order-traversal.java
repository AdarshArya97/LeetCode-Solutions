class Solution {
    public int levels(TreeNode root){
        if(root==null) return 0;
        return 1+Math.max(levels(root.left),levels(root.right));
    }
    public void nEven(TreeNode root, int level,int lvl,List<Integer>arr){
        if(root==null) return;
        if(lvl%2==0){
            if(level==lvl) arr.add(root.val);
            nEven(root.left,level+1,lvl,arr);
            nEven(root.right,level+1,lvl,arr);

        }
        else{
            if(level==lvl) arr.add(root.val);
            nEven(root.right,level+1,lvl,arr);
            nEven(root.left,level+1,lvl,arr);
        }
    }
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        int lvl = levels(root);
        for(int i=0;i<lvl;i++){
            List<Integer> list = new ArrayList<>();
            nEven(root,0,i,list);
            ans.add(list);
        }


        return ans;
    }
}