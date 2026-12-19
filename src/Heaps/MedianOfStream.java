package Heaps;

import java.util.Collections;
import java.util.PriorityQueue;

public class MedianOfStream {

}
class MedianFinder {
    PriorityQueue<Integer> min = new PriorityQueue<>();
    PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());
   // public:
    MedianFinder() {

    }

    void addNum(int num) {
        if(max.size() == 0){
            max.add(num);
        }else if( num < max.peek()){
            max.add(num);
        }else{
            min.add(num);
        }
        if(max.size() == min.size() + 2) {
            min.add(max.remove());
        }
        if(min.size() == max.size() + 2) {
            max.add(min.remove());
        }
    }

    double findMedian() {
        if(max.size() == min.size() + 1) {
            return max.peek();
        }
        if(min.size() == max.size() + 1) {
           return min.peek();
        }else{
             return (min.peek() + max.peek()) / 2.0;
        }
    }
};
