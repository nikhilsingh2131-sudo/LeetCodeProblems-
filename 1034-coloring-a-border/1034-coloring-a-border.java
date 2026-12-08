class Solution {
    public int[][] colorBorder(int[][] grid, int row, int col, int color) {

        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];
        boolean[][] border = new boolean[m][n];

        int original = grid[row][col];

        dfs(grid, row, col, original, visited, border);

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(border[i][j]) {
                    grid[i][j] = color;
                }
            }
        }

        return grid;
    }

    public void dfs(int[][] grid, int r, int c,
                    int original, boolean[][] visited,
                    boolean[][] border) {

        int m = grid.length;
        int n = grid[0].length;

        visited[r][c] = true;

        int count = 0;

        if(r-1 >= 0 && grid[r-1][c] == original) {
            count++;

            if(!visited[r-1][c]) {
                dfs(grid, r-1, c, original, visited, border);
            }
        }

        if(r+1 < m && grid[r+1][c] == original) {
            count++;

            if(!visited[r+1][c]) {
                dfs(grid, r+1, c, original, visited, border);
            }
        }

        if(c-1 >= 0 && grid[r][c-1] == original) {
            count++;

            if(!visited[r][c-1]) {
                dfs(grid, r, c-1, original, visited, border);
            }
        }

        if(c+1 < n && grid[r][c+1] == original) {
            count++;

            if(!visited[r][c+1]) {
                dfs(grid, r, c+1, original, visited, border);
            }
        }

        if(count < 4) {
            border[r][c] = true;
        }
    }
}