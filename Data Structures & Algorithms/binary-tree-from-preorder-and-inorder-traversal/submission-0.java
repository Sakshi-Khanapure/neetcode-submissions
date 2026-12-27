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
    HashMap<Integer, Integer> inOrderMap;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        inOrderMap=new HashMap<>();
        for(int i=0;i<inorder.length;i++)
        {
            inOrderMap.put(inorder[i],i);
        }
        return build(preorder,0,preorder.length-1,0,inorder.length-1);
    }
    public TreeNode build(int[]preorder, int  preStart,int preEnd,int inStart,int inEnd)
    {
        if(preStart>preEnd) return null;
        TreeNode root=new TreeNode(preorder[preStart]);
        int index=inOrderMap.get(root.val);
        int leftSize=index-inStart;
        root.left=build(preorder,preStart+1,preStart+leftSize,inStart,index-1);
        root.right=build(preorder,preStart+leftSize+1,preEnd,index+1,inEnd);
        return root;
    }
}
