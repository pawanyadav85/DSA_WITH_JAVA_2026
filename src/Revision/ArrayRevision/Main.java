package Revision.ArrayRevision;


public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 43, 4, 5,};
        int n = arr.length;
        int j = n - 1;
        for (int i = 0; i < n; i++) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;

        }
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
    }
}

