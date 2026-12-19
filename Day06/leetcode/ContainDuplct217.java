import java.util.*;
public class ContainDuplct217 {
    public static void main(String[] args) {
        int[] a = {1,2,3,1};
        HashSet<Integer> set = new HashSet<>();
        for(int n:a){
            if(set.contains(n)){
                System.out.println(true);
                return;
            }
            set.add(n);
        }
        System.out.println(false);
    }
}
