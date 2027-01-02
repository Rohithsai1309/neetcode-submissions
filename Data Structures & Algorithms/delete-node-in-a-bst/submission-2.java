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
    public TreeNode deleteNode(TreeNode root, int key) {
        TreeNode temp=root,dummy=new TreeNode(0),poi=dummy;
        dummy.left=root;
        if(temp==null )return null;
        while(temp!=null && temp.val!=key){
            poi=temp;
            if(temp.val>key){
                temp=temp.left;
            }
            else{
                temp=temp.right;
            }
        }
        if(temp==null)return root;
        if(temp.left==null && temp.right==null){
            del(poi,temp);
        }
        else if(temp.left!=null && temp.right!=null){
            TreeNode toMove=temp.right.left,toGo=temp.left;
            if(poi.left==temp){
                temp.right.left=temp.left;
                poi.left=temp.right;
            }
            else{
                temp.right.left=temp.left;
                poi.right=temp.right;
            }
            while(toGo!=null && toGo.right!=null){
                toGo=toGo.right;
            }
            toGo.right=toMove;
        }
        else if(temp.left!=null){
            TreeNode t1=temp.left;
            if(poi.left==temp){
                del(poi,temp);
                poi.left=t1;
            }
            else{
                del(poi,temp);
                poi.right=t1;
            }
        }
        else{
            TreeNode t1=temp.right;
            if(poi.left==temp){
                del(poi,temp);
                poi.left=t1;
            }
            else{
                del(poi,temp);
                poi.right=t1;
            }
        }
        return dummy.left;
    }
    public void del(TreeNode curr,TreeNode fin){
        if(curr.left==fin){
            curr.left=null;
        }
        else curr.right=null;
    }
}