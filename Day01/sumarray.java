import java.util.Scanner;

public class sumarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of arrary: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        int sum = 0;
        System.out.println("enter the number to add: ");
        for(int i = 0; i<n; i++){
             a[i] = sc.nextInt();
             sum += a[i];
        }
        System.out.println("total sum: "+sum);
        sc.close();
    }
    
}
