public class SumArray{
    static int sum(int[] a, int n){
        if(n==0)
            return 0;
        return a[n-1] + sum(a, n-1);
    }
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40};
        System.out.println("Sum : "+sum(a,a.length));
    }
}