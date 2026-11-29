package Map_and_Set;

import java.util.HashMap;

public class HashMapExample {
    static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(27, "Pawan Yadav");
        map.put(17, "Rahul Yadav");
        map.put(47, "Vijay Yadav");
        map.put(77, "Ajay Yadav");
        map.put(87, "Roshni Yadav");
        System.out.println(map);
        System.out.println(map.remove(27));
        System.out.println(map.remove("Yadav"));
        System.out.println(map.size());
        System.out.println(map.get(17));
        for (int ele : map.keySet()) {
            System.out.println(ele + " " + map.get(ele));
        }
    }
}
