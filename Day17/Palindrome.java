public class Palindrome {
    static boolean check(String s, int left, int right){
        if(left>=right)
            return true;
        if(s.charAt(left)!=s.charAt(right))
            return false;
        return check(s,left+1, right -1);
    }
    public static void main(String[] args){
        String s = "madam";
        if(check(s, 0, s.length()-1))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}
