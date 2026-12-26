class Solution {
    public int numRookCaptures(char[][] board) {

        int count =0;

        for(int  i=0;i<8 ; i++){
            for(int j=0;j<8 ; j++){
                if(board[i][j]=='R'){
                    count +=check(board , i , j );
                }
            }
        }
        return count;
    }public int check(char[][]board , int i , int j){
        

         int count = 0;

        // Up
        for (int x = i - 1; x >= 0; x--) {

            if (board[x][j] == 'B') break;

            if (board[x][j] == 'p') {
                count++;
                break;
            }
        }

        // Down
        for (int x = i + 1; x < 8; x++) {

            if (board[x][j] == 'B') break;

            if (board[x][j] == 'p') {
                count++;
                break;
            }
        }

        // Left
        for (int y = j - 1; y >= 0; y--) {

            if (board[i][y] == 'B') break;

            if (board[i][y] == 'p') {
                count++;
                break;
            }
        }

        // Right
        for (int y = j + 1; y < 8; y++) {

            if (board[i][y] == 'B') break;

            if (board[i][y] == 'p') {
                count++;
                break;
            }
        }

        return count;

    }
}