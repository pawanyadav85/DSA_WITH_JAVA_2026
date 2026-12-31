package Revision.ArrayRevision.example2;

import java.util.PriorityQueue;

public class ReverseApplySelectionSort {
    static void main() {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int[] arr  = {1,63,2,4,6,3,67};
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int max = Integer.MIN_VALUE;
            int idx = -1;
            for(int j = n - 1; j >= i ; j--){
                if(arr[j] < max){
                    max = arr[j];
                    idx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[idx];
            arr[idx] = temp;
        }
        for(int ele : arr){
            System.out.print(ele + " ");
        }
    }
}
