package Backtracking;

public class Nqueen {
    static void main(String[] args) {
        int n = 4;
        char [][] chessBoard = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                chessBoard[i][j] = 'X';
            }
        }
        nQueeens(0,chessBoard);
    }
    private static void nQueeens(int row, char[][] chessBoard) {
        int n = chessBoard.length;
        if(row == n){
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(chessBoard[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println();
            return ;
        }
        for (int col = 0; col < n; col++) {
            if(canQueenPlace(row,col,chessBoard)){
                chessBoard[row][col] = 'Q';       // mark the Queeen
                nQueeens(row + 1,chessBoard);  // move to the next row
                chessBoard[row][col] = 'X';          // unMark
            }
        }
    }

    private static boolean canQueenPlace(int row, int col, char[][] chessBoard) {
        int n = chessBoard.length;
        int i = row - 1;    // checks  column
        while(i >= 0){
            if(chessBoard[i][col] == 'Q'){
                return false;
            }
            i--;
        }
        // check left diagonal
         i = row - 1;
        int j = col - 1;
        while(i >= 0 && j >=0){
            if(chessBoard[i][j] == 'Q'){
                return false;
            }
            i--;
            j--;
        }
        //                                        check right diagonal
        i = row - 1;
         j = col + 1;
        while(i >= 0 && j < n){
            if(chessBoard[i][j] == 'Q'){
                return false;
            }
            i--;
            j++;
        }
        return true;
    }
}