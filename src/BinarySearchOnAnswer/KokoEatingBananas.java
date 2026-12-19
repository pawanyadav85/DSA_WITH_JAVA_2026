package BinarySearchOnAnswer;

public class KokoEatingBananas {
    public int minEatingSpeed(int[] piles, int h) {
        int max = Integer.MIN_VALUE;
        for(int ele : piles){
            max = Math.max(max,ele);
        }
        int lo = 1 , hi = max;
        int speed = -1;
        while(lo <= hi){
            int mid = lo + (hi - lo)/2;
            if(speed(mid,piles) <= h){
                hi = mid - 1;
                speed = mid;
            }else{
                lo = mid + 1;
            }
        }
        return speed;
    }
    private int speed(int mid, int[] piles) {
        int h = 0 ;
        for(int ele : piles){
            if(ele % mid == 0 ){
                h += ele / mid;
            }else{
                h += (ele / mid + 1);
            }
        }
        return h;
    }
}
