package Revision.BasicPractice;

public class DiviserNumber {
    static void main() {
        int n = 15;
        for (int i = 1; i <= n; i++) {
            if(n % i == 0){
                System.out.print(i + " ");
            }
        }
    }
}
