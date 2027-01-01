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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode fin=new TreeNode(val);
        TreeNode t=root;
        if(root==null){
            return fin;
        }
        helper(t,fin);
        return root;
    }

    public void helper(TreeNode root,TreeNode fin){
        if(root==null){
            return ;
        }
        if(root.val>fin.val){
            if(root.left==null){
                root.left=fin;
            }
            else{
                helper(root.left,fin);
            }
        }
        else{
                if(root.right==null){
                    root.right=fin;
                }
                else{
                    helper(root.right,fin);
                }
        }
    return;
    }
}