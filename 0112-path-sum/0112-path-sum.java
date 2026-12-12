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
    int ans=0;
    public void fun(TreeNode root,int sum,int target){
        if(root!=null){
            sum+=root.val;
        }
        if(root.left==null && root.right==null){
            if(sum==target){
                ans+=1;
                return;
            }
            else{
                return;
            }
        }
        if(root.left!=null){
            fun(root.left,sum,target);
        }
        if(root.right!=null){
            fun(root.right,sum,target);
        }
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root==null){
            return false;
        }
        fun(root,0,targetSum);
        if(ans>=1){
            return true;
        }
        return false;
    }
}