import java.util.*;
public class frequencyCount {
    public static void main(String[] args){
        int[] a = {2, 3, 2, 5, 3, 2};
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int n : a) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }
        System.out.println(map);
    }
}
