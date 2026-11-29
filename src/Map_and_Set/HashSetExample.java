package Map_and_Set;

import java.util.HashSet;

public class HashSetExample {
    static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(77);
        set.add(21);
        set.add(45);
        set.add(34);
        set.add(5);
        set.add(59);
        set.add(56);
        set.add(56);
        System.out.println(set.size());
        System.out.println(set.contains(8));
        System.out.println(set.contains(21));
        System.out.println(set.remove(34));
        System.out.println(set.size());
        System.out.println(set.contains(34));
        System.out.println(set);
    }
}
