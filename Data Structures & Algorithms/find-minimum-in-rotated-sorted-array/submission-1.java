class Solution {
    public int findMin(int[] nums) {
        /*******O(N)************/
        // int min=nums[0];
        // for(int n: nums){
        //     min=Math.min(min,n);
        // }
        // return min;
    /*******O(logN)************/
        int l=0, r=nums.length-1;
        int min=nums[0];
        while(l<r){
            int mid=l+(r-l)/2;
            
            
            if(nums[mid]>nums[r]){
                //right side sorted
               l=mid+1;

            }else{
                //left side sorted
                r=mid;
            }
        }
        return nums[l];
        
    }
}
