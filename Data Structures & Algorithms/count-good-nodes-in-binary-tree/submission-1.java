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
    int count=0;
    public int goodNodes(TreeNode root) {
    int max = Integer.MIN_VALUE;
    return good(root,max);
    }

    public void good1(TreeNode root, int max){
        if(root ==null){
           return;
        }
        if(root.val>=max){
            max = root.val;
            count++;
        }
        good(root.left,max);
        good(root.right,max);
    }

    public int good(TreeNode root, int max){
        if(root ==null){
            return 0;
        }
        int left = good(root.left, Math.max(max,root.val));
        int right = good(root.right, Math.max(max,root.val));
        if(root.val>=max){
            return 1 + left+right;
        }
        return left+right;
    }

}
