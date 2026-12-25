import java.util.*;
public class BinarySearch{
    public static void main(String[] args){
        int[] a = {10, 20, 30, 40, 50, 60, 70};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter target to find: ");
        int target = sc.nextInt();
        int low = 0, high = a.length-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            System.out.println("Mid : "+mid);
            if(a[mid]==target){
                System.out.println(mid);
                return;
            }else if(a[mid]<target){
                low = mid+ 1;
            }else{
                high = mid-1;
            }
        }
        System.out.println(-1);
    }
}