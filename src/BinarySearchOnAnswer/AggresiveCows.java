package BinarySearchOnAnswer;

public class AggresiveCows {
    public int aggressiveCows(int[] arr, int k) {
        int n = arr.length;
        int lo = arr[0];
        int hi = arr[n - 1] - arr[0];
        int ans = 0;
        while(lo <= hi){
            int mid = lo + (hi - lo ) / 2;
            if(idValid(arr,k,mid)){
                ans = mid;
                hi = mid - 1;
            }else{
                lo = mid + 1;
            }
        }
        return ans;
    }
    private boolean idValid(int[] arr, int k, int mid) {
        int count = 1;
        int lastpos = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i] - lastpos >= mid){
                count++;
                lastpos = arr[i];
            }
            if(count >= k){
                return true;
            }
        }
        return false;
    }
}
