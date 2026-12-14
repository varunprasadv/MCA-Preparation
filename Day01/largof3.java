import java.util.Scanner;

public class largof3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter 3 number: ");
        int a= sc.nextInt();
        int b= sc.nextInt();
        int c= sc.nextInt();
        if(a>=b&&a>=c){
            System.out.println("largest: "+a);
        }else if(b>=a&&b>=c){
            System.out.println("largest: "+b);
        }else{
            System.out.println("largest: "+c);
        }
        sc.close();
    }
}
