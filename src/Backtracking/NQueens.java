package Backtracking;

import java.util.ArrayList;
import java.util.List;

public class NQueens {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] chessBoard = new char[n][n];
      int p =  chessBoard.length;
      NQueen(0,chessBoard,ans);
        return ans ;
    }

    private void NQueen(int row, char[][] chessBoard, List<List<String>> ans) {
        int n = chessBoard.length;
        for(int col = 0 ; col < n ; col++){
            if(canNQueen(row , col , chessBoard)){        // check karo
                chessBoard[row][col] = 'Q';           //mark karo
                chessBoard[row][col] = 'x';
            }
        }
    }
    private boolean canNQueen(int row, int col, char[][] chessBoard) {
        int i = row - 1;
        // check the colum
        while (i >= 0){
            if(chessBoard[i][col] == 'Q'){
                return false;
            }
            i--;
        }
        i = row - 1;
       int  j = col - 1;
       while(i >= 0 && j >= 0){
           if (chessBoard[i][j] == 'Q'){
               return false;
           }
           i--;
           j--;
       }
        i = row - 1;
          j = col + 1;
        while(i >= 0 && j < chessBoard.length){
            if (chessBoard[i][j] == 'Q'){
                return false;
            }
            i--;
            j++;
        }
        return true;
    }
}
