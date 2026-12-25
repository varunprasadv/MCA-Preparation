import java.util.Scanner;
public class SearchInsert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = {1, 3, 5, 6};
        System.out.println("Enter target: ");
        int target = sc.nextInt();
        int low = 0, high = a.length-1;
        int position = a.length;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(a[mid]==target){
                position = mid;
                break;
            }else if(a[mid]<target){
                low = mid+1;
            }else{
                position = mid;
                high = mid -1;
            }
        }
        System.out.println("Position: "+position);
        sc.close();
    }
}
