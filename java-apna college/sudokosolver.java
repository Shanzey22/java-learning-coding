


public class sudokosolver {
    public boolean isSafe(char[][] board,int row,int col,int number){
        //row & column
        for(int i=0;i<board.length;i++){
            if(board[i][col] ==(char)(number +'0')){
                return false;
            }
            if(board[row][i]==(char)(number+'0')){
                return false;
            }
        }
        //grid
        int sr=(row/3)*3;
        int sc=(col/3)*3;

        for(int i=sr;i<sr+3;i++){
            for(int j=sc;j<sc+3;j++){
                if(board[i][j]==(char)(number+'0')){
                    return false;
                }
            }
        }
        
    
    return true;
}
public boolean helper(char[][] board,int row,){
    if(row==board.length){
        return true;
    }
}
public void solveSudoko(char[][] board){
    helper(board,0,0);
}
}