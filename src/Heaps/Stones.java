package Heaps;

import java.util.PriorityQueue;

public class Stones {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int ele : stones){
            pq.add(ele);
        }
        int top = pq.remove();
        int sTop = pq.peek();
        int Smax = top - sTop;
        if(Smax == 1){
            pq.remove(top);
        }
        return 0;
    }
}
