package BinarySearchOnAnswer;

import java.util.ArrayList;

public class DaysFinds {
    public int leastWeightCapacity(ArrayList<Integer> arr, int d) {
        // code here
        // Find range
        int sum = 0;
        int max = Integer.MIN_VALUE;
        for(int ele : arr){
            max = Math.max(max,ele);
            sum += ele;
        }
        int lo = sum;
        int hi = max;
        int ans = -1;
        while(lo <= hi){
            int mid = lo + (hi - lo) / 2;
            if(possible(mid,arr) <= d){
                hi = mid -1;
                ans = mid;
            }else{
                lo = mid + 1;
            }
        }
        return ans;
    }
    private int possible(int mid, ArrayList<Integer> arr) {
        int days = 0;
        int c = mid;
        for(int ele : arr){
            if(c >= ele){
                c -= ele;
            }else{
                days ++;
                c = mid - ele;
            }
            days ++;
        }
        return days;
    }
}
