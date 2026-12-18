import java.util.*;
public class hashmapdemo {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Apple", 3);
        map.put("Mango", 5);
        map.put("Orange", 2);
        System.out.println(map.get("Mango"));
        System.out.println(map.containsKey("Apple"));
    }    
}
