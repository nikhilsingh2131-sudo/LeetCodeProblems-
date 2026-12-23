/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {

        int[][] mat = new int[m][n];

        // Fill matrix with -1
        for (int i = 0; i < m; i++) {
            Arrays.fill(mat[i], -1);
        }

        int top = 0;
        int bottom = m - 1;
        int left = 0;
        int right = n - 1;

        while (head != null && top <= bottom && left <= right) {

            // Left to Right
            for (int i = left; i <= right && head != null; i++) {
                mat[top][i] = head.val;
                head = head.next;
            }
            top++;

            // Top to Bottom
            for (int i = top; i <= bottom && head != null; i++) {
                mat[i][right] = head.val;
                head = head.next;
            }
            right--;

            // Right to Left
            for (int i = right; i >= left && head != null; i--) {
                mat[bottom][i] = head.val;
                head = head.next;
            }
            bottom--;

            // Bottom to Top
            for (int i = bottom; i >= top && head != null; i--) {
                mat[i][left] = head.val;
                head = head.next;
            }
            left++;
        }

        return mat;
    }
}
