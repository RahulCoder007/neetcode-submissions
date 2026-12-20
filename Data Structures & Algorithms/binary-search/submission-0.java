class Solution {
    public int search(int[] nums, int target) {
        int n=nums.length;
        int high=n-1;
        int low=0;
        int mid=(low+high)/2;

        System.out.println(mid);
        while(high>=low){
            if(target>nums[mid]){
                low=mid+1;
                mid=(low+high)/2;
                
            }else if(target<nums[mid]){
                high=mid-1;
                mid=(low+high)/2;
                
            }else{
                return mid;
            }
        }
        return -1;
    }
}
