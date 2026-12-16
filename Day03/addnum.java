import java.util.Scanner;
public class addnum{
    static int add(int a, int b){
        return a+b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first num: ");
        int a = sc.nextInt();
        System.out.println("Enter second num: ");
        int b = sc.nextInt();
        int result = add(a,b);
        System.out.println("Sum ="+ result);
    }
}