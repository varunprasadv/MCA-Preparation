import java.util.Scanner;
public class charcount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String s = sc.nextLine();
        System.out.println("Enter a character: ");
        char ch = sc.nextLine().charAt(0);
        int count = 0;
        for(int i = 0; i<s.length()-1;i++){
            if(s.charAt(i)==ch){
                count++;
            }
        }
        System.out.println("Count: "+count);
    }
}
