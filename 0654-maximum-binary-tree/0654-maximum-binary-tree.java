class Solution {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        if (nums.length == 0) {
            return null;
        }
        int z = nums[0], y = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > z) {
                z = nums[i];
                y = i;
            }
        }
        int[] a = new int[y];
        int[] b = new int[nums.length - y - 1];
        for (int i = 0; i < nums.length; i++) {
            if (i < y) {
                a[i] = nums[i];
            }
            else if (i > y) {
                b[i - y - 1] = nums[i];
            }
        }

        TreeNode root = new TreeNode(z);
        root.left = constructMaximumBinaryTree(a);
        root.right = constructMaximumBinaryTree(b);

        return root;
    }
}