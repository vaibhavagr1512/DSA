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
    TreeNode newRoot = null;
    TreeNode current = null;
    public TreeNode increasingBST(TreeNode root) {
        inorder(root);
        return newRoot;
    }

    public void inorder(TreeNode root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        if (newRoot == null) {
            newRoot = root;
            current = root;
        } 
        else {
            current.right = root;
            current = root;
        }
        root.left = null;
        inorder(root.right);
    }
}