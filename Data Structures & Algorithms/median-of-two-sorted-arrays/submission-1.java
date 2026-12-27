class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

    int n=nums1.length;
    int m=nums2.length;

    int[] nums3=new int[n+m];

    System.arraycopy(nums1,0,nums3,0,n);
    System.arraycopy(nums2,0,nums3,n,m);

    Arrays.sort(nums3);
    System.out.println(Arrays.toString(nums3));
    int mid=nums3.length/2;

    return (nums3.length%2==0) ? (nums3[mid]+nums3[mid-1])/2.0 : nums3[mid];



    /**********O(n+m)**************/    

        // System.arraycopy()
        // int[] nums3=new int[n+m];
        // int i=0,j=0,k=0;
        // while(i<nums1.length && j<nums2.length){
        //     if(nums1[i]<nums2[j]){
        //         nums3[k++]=nums1[i++];
        //     }else{
        //         nums3[k++]=nums2[j++];
        //     }
        // }
        // while(i<nums1.length)
        // nums3[k++]=nums1[i++];
        // while(j<nums2.length)
        // nums3[k++]=nums2[j++];
        // int mid=nums3.length/2;

        // return (nums3.length%2==0) ? (nums3[mid]+nums3[mid-1])/2.0 : nums3[mid];
    }
}
