import java.util.Scanner;
public class linearS {
    static int search(int arr[], int target){
        for(int i = 0;i<arr.length;i++){
            if(arr[i]== target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array element: ");
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter target: ");
        int target = sc.nextInt();
        int result = search(arr, target);
        if(result==-1){
            System.out.println("Element not foud");
        }else{
            System.out.println("Element found at index: "+result);
        }
    }
}
