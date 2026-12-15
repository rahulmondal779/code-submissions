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
    int preOrderIndex = 0;
    Map<Integer, Integer> mapOfInOrder = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i = 0; i< inorder.length; i++){
            mapOfInOrder.put(inorder[i], i);
        }

        return makeTree(0, inorder.length-1, preorder);
    }

    public TreeNode makeTree(int inOrderStart, int inOrderEnd, int[]preorder) {

        if(inOrderStart > inOrderEnd) {
            return null;
        }

        int rootNodeValue = preorder[preOrderIndex++];
        TreeNode rootNode = new TreeNode(rootNodeValue);

        int inOrderIndexroot = mapOfInOrder.get(rootNodeValue);
        rootNode.left = makeTree(inOrderStart, inOrderIndexroot-1, preorder);
        rootNode.right = makeTree(inOrderIndexroot+1, inOrderEnd, preorder);

        return rootNode;
        
    }
}