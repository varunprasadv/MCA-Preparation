import java.util.Scanner;
public class binaryS {
    static int search(int arr[], int target){
        int low =0;
        int high= arr.length-1;
        while(low<high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]<target){
                low=mid+1;
            }else{
                high = mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter sorted array: ");
        for(int i=0; i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter target: ");
        int target = sc.nextInt();
        int result = search(arr, target);
        if(result==-1){
            System.out.println("Not found");
        }else{
            System.out.println("Found at index: "+result);
        }
    }
}
