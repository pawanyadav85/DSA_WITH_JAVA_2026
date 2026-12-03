package Bit_Manupulation;

public class SwapNumber {
    static void main(String[] args) {
        int a = 3;
        int b = 8;
        System.out.println("Before swapping the number is : " + a + " " + b);
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("After swapping the Number is : " + a + " " + b);
    }
}
