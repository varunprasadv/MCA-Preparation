import java.util.*;
public class ValidParentheses20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter brackets in order: ");
        String str = sc.next();
        ArrayDeque<Character> s = new ArrayDeque<>();
        for(char c:str.toCharArray()){
            if(c=='('||c=='['||c=='{'){
                s.push(c);
            }else{
                if(s.isEmpty()){
                    System.out.println(false);
                    return;
                }
                char top = s.pop();
                if( (c==')' && top!='(') || (c==']'&&top != '[') || (c=='}'&&top!='{')){
                    System.out.println(false);
                    return;
                }
            }
        }
        System.out.println(s.isEmpty());
    }
}
