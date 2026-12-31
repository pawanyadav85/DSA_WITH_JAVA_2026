package Basic;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class Summit {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();
            while (t-- > 0) {
                int n = sc.nextInt();
                int[] zp = new int[n];
                for (int i = 0; i < n; i++) {
                    zp[i] = sc.nextInt();
                }
                Arrays.sort(zp);
                HashSet<Integer> used = new HashSet<>();
                long mz = 0;
                for (int x : zp) {
                    int moves = 0;
                    while (used.contains(x)) {
                        int p = x & -x;
                        x += p;
                        moves++;
                    }
                    used.add(x);
                    mz += moves;
                }
                System.out.println(mz);
            }
            sc.close();
        }
    }

