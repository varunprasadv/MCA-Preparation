import java.util.Scanner;
public class ReverseS344 {
    static void reverseString(char[] s){
        int left = 0, right = s.length-1;
        while(left<right){
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        char[] s = sc.nextLine().toCharArray();
        reverseString(s);
        System.out.println(s);
    }
}