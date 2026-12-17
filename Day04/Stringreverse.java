import java.util.Scanner;
public class Stringreverse{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a string: ");
        String s = sc.nextLine();
        StringBuilder result = new StringBuilder(s);
        System.out.println("Reverse: "+result.reverse());
    }
}