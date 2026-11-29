package Heaps;

import java.util.Collections;
import java.util.PriorityQueue;

public class PriorityQueueSTL {
    static void main(String[] args) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(10);
        pq.offer(20);
        pq.offer(30);
        System.out.println(pq);
        System.out.println(pq.peek());
        System.out.println(pq.size());
        System.out.println(pq.remove());
        System.out.println(pq);
        for (int ele : pq) {
            System.out.print(ele + " ");
        }
    }
}
