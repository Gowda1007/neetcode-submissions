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
    public TreeNode invertTree(TreeNode root) {
        TreeNode temp = root;
        if (temp == null)
            return null;
        invertTree(temp.left);
        invertTree(temp.right);

        TreeNode dummy = temp.left;
        temp.left = temp.right;
        temp.right = dummy;
        return root;
    }
}
