package Map_and_Set;

import java.util.TreeSet;

public class TreeSetExample {
    static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(50);
        set.add(20);
        set.add(35);
        System.out.println(set);
    }
}
