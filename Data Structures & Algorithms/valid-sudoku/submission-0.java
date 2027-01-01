class Solution {
    public boolean isvalid(char board[][],int row,int col,char digit){
        //horizontal checking
        for(int i=0;i<9;i++){
            if(board[row][i]==digit && i!=col){
                return false;
            }
        }
        //vertical checking
        for(int i=0;i<9;i++){
            if(board[i][col]==digit && i!=row){
                return false;
            }
        }
        //block cheacking
        int sr=(row/3)*3;
        int sc=(col/3)*3;
        for(int i=sr;i<=sr+2;i++){
            for(int j=sc;j<=sc+2;j++){
                if(i==row && j==col){
                    continue;
                }
                if(board[i][j]==digit){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]!='.'){
                    if(!isvalid(board,i,j,board[i][j])){
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
