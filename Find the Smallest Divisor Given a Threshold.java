class Solution {
    public int sums(int[] arr, int div) {
        int n = arr.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += Math.ceil((double)(arr[i]) / (double)(div));
        }
        return sum;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int n=nums.length;
        if(n>threshold){
            return -1;
        }
        int maxi = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if(nums[i]>maxi){
                maxi=nums[i];
            }
        }
        int low=1;
        int high= maxi;
        for(int i=0;i<n;i++){
            if(nums[i]>high){
                high=nums[i];
            }
        }
        while(low <= high){
            int mid=(low+high)/2;
            if(sums(nums, mid)<=threshold){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
        
    }
}
