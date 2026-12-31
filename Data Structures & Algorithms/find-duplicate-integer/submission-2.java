class Solution {
    public int findDuplicate(int[] nums) {
    /****************O(n) space*********************/
       //  Set<Integer> set=new HashSet<>();
        // for(int i=0;i<nums.length;i++){
        //    if(set.contains(nums[i]))
        //    return nums[i];
        //    set.add(nums[i]);
        // }
        // for(int num:nums){
        //     if(!set.add(num))
        //     return num;
        // }
        // return 0;

    /****************O(1) space*********************/

    // array_index=nodes and array_value=next_node
    int slow=nums[0], fast=nums[0];
    // Phase 1: Find the intersection point inside the cycle
    //using do-while bcoz initially both slow-fast are equal

    do{
        slow=nums[slow];
        fast=nums[nums[fast]];
    }while(slow!=fast);

    // Phase 2: Find the entrance to the cycle (the duplicate number)
    slow=nums[0];
    while(slow!=fast){
        slow=nums[slow];
        fast=nums[fast];
    }
    return fast;

    }
}
