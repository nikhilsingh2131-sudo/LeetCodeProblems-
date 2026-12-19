class Solution {
    public void gameOfLife(int[][] board) {
        int m = board.length, n = board[0].length;
        // res stores the next generation so the old board stays untouched while counting
        int[][] res = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int cnt = 0;
                // Count the live neighbours among the 8 surrounding cells
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) continue;   // Skip the cell itself
                        int r = i + dr, c = j + dc;
                        // Inside the board and alive
                        if (r >= 0 && r < m && c >= 0 && c < n && board[r][c] == 1)
                            cnt++;
                    }
                }
                if (board[i][j] == 1)
                    res[i][j] = (cnt == 2 || cnt == 3) ? 1 : 0;   // Live cell survives with 2 or 3 neighbours
                else
                    res[i][j] = (cnt == 3) ? 1 : 0;               // Dead cell is born with exactly 3 neighbours
            }
        }
        // Copy the next generation into the board (LeetCode checks the original array)
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = res[i][j];
            }
        }
    }
}