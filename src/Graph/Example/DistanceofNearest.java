package Graph.Example;


import Graph.NumberOfEnclaves;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class DistanceofNearest {
    public class Pair {
        int row;
        int col;

        public Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }
    public ArrayList<ArrayList<Integer>> nearest(int[][] arr) {
        // code here
        int m = arr.length;
        int n = arr[0].length;
        int [][] ans = new int[m][n];
        Queue<Pair> q = new LinkedList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (arr[i][j] == 1) {
                    q.add(new Pair(i,j));
                }
            }
        }

        while (q.size() > 0) {
            Pair front = q.remove();
            int row = front.row, col = front.col;
            //rotting left
            if (col - 1 >= 0 && arr[row][col - 1] == 0 && ans[row][col - 1] == 0) {
                ans[row][col - 1] = ans[row][col] + 1;
                q.add(new Pair(row,col - 1));
            }
            //rotting right
            if (col + 1 < n && arr[row][col + 1] == 0 &&  ans[row][col + 1] == 0 ) {
                ans[row][col + 1] = ans[row][col] + 1;
                q.add(new Pair(row,col + 1));
            }
            //rotting up
            if (row - 1 >= 0 && arr[row - 1][col] == 0  &&  ans[row - 1][col] == 0) {
                ans[row - 1][col] = ans[row][col] + 1 ;
                q.add(new Pair(row - 1,col));
            }
            //rotting right
            if (row + 1 < m && arr[row + 1][col] == 0  &&  ans[row + 1][col] == 0) {
                ans[row + 1][col] = ans[row][col] + 1;
                q.add(new Pair(row + 1 , col ));
            }
        }
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            ArrayList<Integer> temp = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                temp.add(ans[i][j]);
            }
            result.add(temp);
        }
        return result;
    }
}
