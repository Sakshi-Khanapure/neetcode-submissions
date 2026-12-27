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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
// Serialize both trees with preorder traversal
        StringBuilder rootStr = new StringBuilder();
        StringBuilder subStr = new StringBuilder();
        serialize(root, rootStr);
        serialize(subRoot, subStr);

        // Check if subRoot's serialization is a substring of root's
        return rootStr.toString().contains(subStr.toString());
    }

    private void serialize(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append(",#");
            return;
        }
        // Leading comma ensures ",4" won't match inside ",14"
        sb.append(",").append(node.val);
        serialize(node.left, sb);
        serialize(node.right, sb);
    }
}
