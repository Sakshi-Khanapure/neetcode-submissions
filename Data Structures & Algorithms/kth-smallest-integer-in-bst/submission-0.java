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
    int count,result=0;
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> l=new ArrayList<>();
        inOrder(root,l,k);
        return result;
    }
    public void inOrder(TreeNode root, List<Integer> l,int k)
    {  if(root==null || count>k)return;
      inOrder(root.left,l,k);
      l.add(root.val);
      count++;
      if(count==k)
      {
        result=root.val;
      }
      inOrder(root.right,l,k);

    }
}
