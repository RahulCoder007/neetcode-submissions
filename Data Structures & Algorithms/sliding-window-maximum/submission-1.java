class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        int[] res=new int[n-k+1];
    //     /***********O(n2)*************/
    //   for(int i=0;i<n-k+1;i++){
    //     int max=nums[i];
    //     for(int j=i+k-1;j>i;j--){
    //         max=Math.max(max,nums[j]);
    //     }
    //     res[i]=max;
    //maxHeap for max element
    Queue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());

    // List<Integer> res=new ArrayList<>();
    int i=0;
    for(;i<k;i++){
        queue.add(nums[i]);
    }
    res[0]=queue.peek();

    queue.remove(nums[0]);


    for(;i<n;i++){
        queue.add(nums[i]);
        res[i-k+1]=queue.peek();
        queue.remove(nums[i-k+1]);
    }

        
      
    return res;
        
    }
}
