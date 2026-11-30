class Solution {
    int m ;
    int n ;
    public int numIslands(char[][] grid) {
        m = grid.length ;
        n = grid[0].length ;

        int count =0;

        for(int i =0; i< m ; i++){
            for(int j =0 ;j<n ; j++){
                if(grid[i][j]=='1'){
                   count++;
                   dfs(grid , i , j);
                }
            }
        }

        return count;
        
    }  void dfs(char[][] grid, int r , int c){
        if(r<0 || c<0 || r>=m || c>=n || grid[r][c]=='0'){
            return;
        }

        if(grid[r][c]=='1'){
            grid[r][c]='0';
        }

        dfs(grid , r+1 , c);
        dfs(grid , r-1 , c);
        dfs(grid , r , c+1);
        dfs(grid , r , c-1);
        
    }
}