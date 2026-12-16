import java.util.Scanner;
public class Sqrt69 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int low = 0;
        int high = x;
        int answer = 0;
        while (low<=high) {
            int mid = low +(high-low)/2;
            if(mid==0||mid<=x/mid){
                answer = mid;
                low=mid+1;
            }else{
                high= mid-1;
            }
        }
        System.out.println(answer);
    }
}
