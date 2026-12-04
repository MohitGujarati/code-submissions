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

  int maxSum = Integer.MIN_VALUE;

  public int maxPathSum(TreeNode root) {

    maxPath(root);

    return maxSum;

  }

  private int maxPath(TreeNode root) {

    if (root == null) {
      return 0;
    }

    int leftNode = Math.max(0,maxPath(root.left));
    int rightNode = Math.max(0,maxPath(root.right));


    maxSum = Math.max(leftNode+rightNode+root.val,maxSum);

    if(leftNode>rightNode){
      return leftNode+root.val;
    }else{
      return rightNode+root.val;
    }
  }
}