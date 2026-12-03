package Bit_Manupulation;

import java.util.Scanner;

public class PowerOfNo {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number is : ");
        int n = sc.nextInt();
        System.out.println("Power of " + n +" is : "+(1<<n));
    }
}
