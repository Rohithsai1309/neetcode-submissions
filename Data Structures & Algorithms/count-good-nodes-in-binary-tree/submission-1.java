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
    public int goodNodes(TreeNode root) {
        if(root==null) return 0;
        if(root.left==null && root.right==null)return 1;
        return help(root,root.val);
    }

    public int help(TreeNode curr,int val){
        if(curr==null)return 0;
        if(curr.val<val){ 
            return help(curr.left,val)+help(curr.right,val);
        }
        return 1 + help(curr.left,Math.max(val,curr.val))+help(curr.right,Math.max(val,curr.val));
    }
}
