class Solution {
    public int countBattleships(char[][] board) {

        int count =0;

        int m = board.length;
        int n = board[0].length ;

        for(int i =0 ; i< m ; i++){
            for(int j =0 ; j< n ; j++){
                if(board[i][j] == 'X'){
                    count ++ ;
                    solve(board , i , j);
                }
            }
        }

        return count;
        
    }  public void solve(char[][] board , int i , int j){

          if (i < 0 || j < 0 || i >= board.length || j >= board[0].length) {
            return ;
        }

        if(board[i][j] == '.'){
            return ;
        }

        board[i][j] = '.' ;

        solve(board , i+1 , j);
        solve(board , i-1 , j);
        solve(board , i , j+1);
        solve(board , i , j-1);

    }
}