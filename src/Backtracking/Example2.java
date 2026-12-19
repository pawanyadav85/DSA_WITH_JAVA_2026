package Backtracking;

public class Example2 {
    static void main(String[] args) {
        int m = 3, n = 3;
        boolean[][] visited = new boolean[m][n];
        System.out.println(paths(0 , 0 , m - 1 , n - 1 , visited , " "));
    }
    private static int paths(int r, int c, int er, int ec , boolean[][] visisted , String s) {
        if(r > er || c > ec || r < 0 || c < 0 || visisted[r][c]){
            return 0;
        }
        visisted[r][c] = true;
        if(r == er && c == ec){
            System.out.println(s);
            visisted[r][c] = false;
            return 1;
        }
        int left = paths( r , c - 1, er, ec , visisted , s + 'L');
        int up = paths( r - 1, c, er , ec , visisted , s + 'U');
        int right = paths(r, c + 1 , er, ec , visisted , s+'R');
        int down = paths(r + 1, c , er, ec , visisted ,s+'D');
        visisted[r][c] = false;
        return right + down + left  + up;
    }
}
