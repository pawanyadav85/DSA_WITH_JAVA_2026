package Bit_Manupulation;

public class Matrix {
    public int matrixScore(int[][] arr) {
        int m = arr.length;
        int n = arr[0].length;
        for (int i = 0; i < m; i++) { // row
            if (arr[i][0] == 0) {
                for (int j = 0; j < n; j++) {
                    arr[i][j] ^= 1;
                }
            }
        }
        for (int j = 0; j < n; j++) {
            int count = 0, ans = 0;
            for (int i = 0; i < m; i++) {
                if (arr[i][j] == 0) {
                    count++;
                } else {
                    ans++;
                }
            }
            if (count > ans) {
                for (int i = 0; i < n; i++) {
                    arr[i][j] ^= 1;
                }
            }
        }
        int sum = 0;
        int pow = 1;

        for (int j = n - 1; j >= 0; j--) {
            int ans = 0;
            for (int i = 0; i < m; i++) {
                if (arr[i][j] == 1) {
                    ans++;
                }
            }
            sum += pow * ans;
            pow *= 2;
        }
        return sum;
    }

}
