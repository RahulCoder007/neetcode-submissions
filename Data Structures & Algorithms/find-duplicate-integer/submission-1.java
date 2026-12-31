class Solution {
    public int findDuplicate(int[] nums) {
        Set<Integer> set=new HashSet<>();

        // for(int i=0;i<nums.length;i++){
        //    if(set.contains(nums[i]))
        //    return nums[i];
        //    set.add(nums[i]);
        // }
        for(int num:nums){
            if(!set.add(num))
            return num;
        }
        return 0;
    }
}
