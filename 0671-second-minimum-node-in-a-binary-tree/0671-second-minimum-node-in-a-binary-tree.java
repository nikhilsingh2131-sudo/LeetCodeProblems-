
class Solution {
    public int findSecondMinimumValue(TreeNode root) {

        Queue<TreeNode> q = new LinkedList<>();

        q.offer(root);

        long first = root.val;
        long ans = Long.MAX_VALUE;

        while (!q.isEmpty()) {

            TreeNode node = q.poll();

            if (node.val > first) {
                ans = Math.min(ans, node.val);
            }

            if (node.left != null) {
                q.offer(node.left);
            }

            if (node.right != null) {
                q.offer(node.right);
            }
        }

        if (ans == Long.MAX_VALUE) {
            return -1;
        }

        return (int) ans;
    }
}
