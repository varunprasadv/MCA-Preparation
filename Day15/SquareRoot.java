import java.util.Scanner;

public class SquareRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = sc.nextInt();
        int low = 0, high=n, ans =0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(mid<=n/Math.max(mid,1)){
                ans=mid;
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        System.out.println("Square root: "+ans);
        sc.close();
    }    
}
