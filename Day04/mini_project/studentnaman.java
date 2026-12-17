import java.util.Scanner;
public class studentnaman{
    static int countvowels(String name){
        int count =0;
        name = name.toLowerCase();
        for(int i=0;i<name.length()-1;i++){
            if("aeiou".indexOf(name.charAt(i))!=-1){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student name: ");
        String name = sc.nextLine().trim();
        System.out.println("Name: "+name);
        System.out.println("Length: "+name.length());
        System.out.println("vowels: "+countvowels(name));
        System.out.println("Uppercase: "+name.toUpperCase());
    }
}