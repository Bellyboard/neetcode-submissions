class Solution {
    public boolean isValidSudoku(char[][] board) {
        // checking each row should have unique character--
        for(int row=0;row<9;row++){
            Set<Character>set=new HashSet<>();
            for(int i=0;i<9;i++){
                if(board[row][i]=='.') continue;
                if(set.contains(board[row][i]))return false;
                set.add(board[row][i]);
            }
        }
                // checking each Column should have unique character--
        for(int row=0;row<9;row++){
            Set<Character>set=new HashSet<>();
            for(int i=0;i<9;i++){
                if(board[i][row]=='.') continue;
                if(set.contains(board[i][row]))return false;
                set.add(board[i][row]);
            }
        }
        for(int square=0;square<9;square++){
              Set<Character>set=new HashSet<>();
              for(int row=0;row<3;row++){
                for(int col=0;col<3;col++){
                    int i=(square/3)*3+row;
                    int j=(square%3)*3+col;
                     if(board[i][j]=='.') continue;
                if(set.contains(board[i][j]))return false;
                set.add(board[i][j]);
                }
              }
        }
        return true;
    }
}
