import java.util.*;
public class combination{
    static void find(int[] a, int target, int index, List<Integer> current){
        if(target == 0){
            System.out.println(current);
            return;
        }
        if(target < 0 || index == a.length){
            return;
        }
        current.add(a[index]);
        find(a, target - a[index], index, current);

        current.remove(current.size() - 1);
        find(a, target, index+1, current);
    }
    public static void main(String[] args){
        int[] a = {2, 3, 6, 7};
        find(a, 7, 0, new ArrayList<>());
    }
}