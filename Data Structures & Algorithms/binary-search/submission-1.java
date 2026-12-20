class Solution {
    public int search(int[] nums, int target) {
        int n=nums.length;
        int high=n-1;
        int low=0;
        int mid=(low+high)/2;
    // Mathematically, low + (high - low) / 2 gives the exact same index as (low + high) / 2, except it prevents integer overflow when low and high are very large numbers.
        while(high>=low){
            mid=(low+high)/2;
            if(target>nums[mid]){
                low=mid+1;
                
                
            }else if(target<nums[mid]){
                high=mid-1;
                
                
            }else{
                return mid;
            }
        }
        return -1;
    }
}
