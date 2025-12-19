
import java.util.*;

public class Tut_96_HashMap {

    static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("China", 120);
        map.put("India", 170);
        map.put("Ghana", 18);

        System.out.println(map);

        if (map.containsKey("Russia")) {
            System.out.println("Key is present");
        } else {
            System.out.println("Key is not present");
        }
        System.out.println(map.get("Russia"));
        System.out.println(map.get("Indonesia"));
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }


    }
}
