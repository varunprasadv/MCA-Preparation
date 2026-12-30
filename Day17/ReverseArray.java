public class ReverseArray{
    static void reverse(int[] a, int left, int right){
        if(left>=right)
            return;
        int temp = a[left];
        a[left] = a[right];
        a[right] = temp;
        reverse(a, left+1, right-1);
    }
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        reverse(a, 0, a.length-1);
        for(int x : a)
            System.out.print(x+" ");
    }
}