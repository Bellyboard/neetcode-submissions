class Solution {
    public boolean isValidSudoku(char[][] board) {
       for(int i=0;i<9;i++){
             HashSet<Character> set1=new HashSet<>();
            for(int j=0;j<9;j++){
                if(board[i][j]=='.')continue;
                if(set1.contains(board[i][j]))return false;
                set1.add(board[i][j]);
            }
        }  
        for(int i=0;i<9;i++){
             HashSet<Character> set1=new HashSet<>();
            for(int j=0;j<9;j++){
                if(board[j][i]=='.')continue;
                if(set1.contains(board[j][i]))return false;
                 set1.add(board[j][i]);
            }
        }
        for(int sq=0;sq<9;sq++){
             HashSet<Character> set1=new HashSet<>();
             for(int i=0;i<3;i++){
                for(int j=0;j<3;j++){
                    int row=(sq/3)*3+i;
                    int col=(sq%3)*3+j;
                     if(board[row][col]=='.')continue;
                if(set1.contains(board[row][col]))return false;
                 set1.add(board[row][col]);
                }
             }
        }
return true;
    }
}
