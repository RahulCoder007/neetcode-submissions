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

     /***********O(nlogk)*************/
    //maxHeap for max element
//     Queue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());

//     // List<Integer> res=new ArrayList<>();
//     int i=0;
//     for(;i<k;i++){
//         queue.add(nums[i]);
//     }
//     res[0]=queue.peek();
    
//     System.out.println(queue);

//     queue.remove(nums[0]);

//  System.out.println(queue); 
//     for(;i<n;i++){
//         queue.add(nums[i]);
//         res[i-k+1]=queue.peek();
//         queue.remove(nums[i-k+1]);
//     }    
//     return res;
    /***********O(n)*************/

    Deque<Integer> dq=new ArrayDeque<>();

    int i;
    for(i=0;i<k;i++){
        //check any smaller element if yes then remove it before adding 
        while(!dq.isEmpty() && nums[i]>=nums[dq.peekLast()]){
            dq.removeLast();
        }
        dq.addLast(i); //adding index
    }
    res[0]=nums[dq.peek()];
    for(;i<n;i++){
        //remove elements which are out of this window
        while(!dq.isEmpty() && dq.peek()<=i-k)
        dq.removeFirst();

        while(!dq.isEmpty() && nums[i]>=nums[dq.peekLast()])
        dq.removeLast();

        dq.addLast(i);

        res[i-k+1]=nums[dq.peek()];

    }
    return res;
        
    }
}
