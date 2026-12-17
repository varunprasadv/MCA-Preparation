import java.util.Scanner;
public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String s = sc.nextLine().toLowerCase();
        boolean palindrome = true;
        int left = 0, right = s.length() -1;
        while(left <right){
            if(s.charAt(left)!=s.charAt(right)){
                palindrome = false;
                break;
            }
            left++;
            right--;
        }
        System.out.println(palindrome?"palindrome":"not palindrome");
    }   
}
