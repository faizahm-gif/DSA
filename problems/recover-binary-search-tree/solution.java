
class Solution {
    TreeNode first = null;
    TreeNode second = null;
    TreeNode prev = null;

    public void recoverTree(TreeNode root) {
        inorder(root);

        // Swap the incorrect node values
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }

    void inorder(TreeNode root) {
        if (root == null) {
            return;
        }

        // Visit left subtree
        inorder(root.left);

        // Check whether BST order is violated
        if (prev != null && prev.val > root.val) {

            if (first == null) {
                first = prev;
            }

            second = root;
        }

        // Update previous node
        prev = root;

        // Visit right subtree
        inorder(root.right);
    }
}
