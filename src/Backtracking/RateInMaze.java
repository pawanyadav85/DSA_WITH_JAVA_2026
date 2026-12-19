package Backtracking;

import java.util.ArrayList;
import java.util.Collection;

public class RateInMaze {
    public int numberOfPaths(int m, int n) {
        // code here
        return paths(0 , 0 , m - 1 , n - 1);
    }

    private int paths(int r, int c, int er, int ec) {
        int right = paths(r, c + 1 , er, ec);
        int down = paths(r + 1, c , er, ec);
        return right + down;
    }
}
