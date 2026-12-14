import java.util.Scanner;

public class arraymin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("enter the number: ");
        for(int i = 0; i<n; i++){
            a[i] = sc.nextInt();
        }
        int min = a[0];
        for(int i = 1; i<n; i++){
            if(a[i]<min)
                min = a[i];
        }
        System.out.println("smallest number is :"+min);
        
        sc.close();
    }
    
}
