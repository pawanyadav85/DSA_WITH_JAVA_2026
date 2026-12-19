package Heaps;

import java.util.PriorityQueue;

public class sort {
    public int[] sortArray(int[] nums , int k) {
        int idx = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int ele : nums){
            pq.add(ele);
            if(pq.size() > k){
                int top = pq.remove();
                nums[idx] = top;
                idx++;
            }
        }
        while(pq.isEmpty()){
            int top = pq.remove();
            nums[idx] = top;
            idx++;
        }
        return new int[]{0};
    }
}
