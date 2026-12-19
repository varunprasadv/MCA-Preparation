import java.util.*;
public class bubblesort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        System.out.println("Enter num to sort: ");
        for(int i = 0;i<5;i++){
            a[i] = sc.nextInt();
        }
        for(int i = 0;i<4;i++){
            for(int j = 0;j<4-i;j++){
                if(a[j]>a[j+1]){
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(a));
    }    
}