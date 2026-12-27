class SearchRange34 {
    public int[] search(int[] nums, int target){
        int first = findFirst(nums, target);
        int last = findLast(nums, target);
        return new int[]{first, last};
    }
    private int findFirst(int[] a, int target){
        int low = 0, high = a.length-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(a[mid]==target){
                ans = mid;
                high = mid-1;
            }else if(a[mid]<target){
                low=mid+1;
            }else{
                high =mid-1;
            }
        }
        return ans;
    }
    private int findLast(int[] a, int target){
        int low = 0, high = a.length-1;
        int ans = -1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(a[mid]==target){
                ans=mid;
                low=mid+1;
            }else if(a[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans;
    }
}
