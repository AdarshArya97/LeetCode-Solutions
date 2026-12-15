class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;
        if(n==1) return 0;
        int lo = 1;
        int hi = n-1;
        while(lo<=hi){
            int mid = lo +(hi-lo)/2;
            if(arr[mid-1]<arr[mid]&&arr[mid]>arr[mid+1]) return mid;
            else if(arr[mid-1]>arr[mid]){
                hi = mid-1;
            }
            else lo = mid+1;
        }
        return lo;
    }
}