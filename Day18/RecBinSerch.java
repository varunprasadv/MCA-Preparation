public class RecBinSerch {
     static int search(int[] a, int low, int high, int target){
        if(low>high)
            return -1;
        int mid = low +(high-low)/2;
        if(a[mid] == target)
            return mid;
        if(a[mid]<target)
            return search(a,mid+1,high,target);
        return search(a, low, mid-1, target);
     }
     public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50, 60};
        int result = search(a, 0, a.length-1, 40);
        System.out.println("Index: "+result);
     }
}
