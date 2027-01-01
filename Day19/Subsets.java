import java.util.*;
public class Subsets {
    static void generate(int[] a, int index, List<Integer> current){
        if(index == a.length){
            System.out.println(current);
            return;
        }
        current.add(a[index]);
        generate(a, index+1, current);

        current.remove(current.size()-1);
        generate(a, index+1, current);
    }
    public static void main(String[] args) {
        int[] a = {1, 2};
        generate(a, 0, new ArrayList<>());
    }
}
