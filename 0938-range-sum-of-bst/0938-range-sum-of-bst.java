class Solution {
    int ans = 0;

    public int rangeSumBST(TreeNode root, int low, int high) {

        if (root == null) {
            return 0;
        }

        sum(root, low, high);

        return ans;
    }

    public void sum(TreeNode root, int low, int high) {

        if (root == null) {
            return;
        }

        if (root.val >= low && root.val <= high) {
            ans += root.val;
        }

        sum(root.left, low, high);
        sum(root.right, low, high);
    }
}