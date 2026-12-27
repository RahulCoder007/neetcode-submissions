class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // System.arrayCopy()
        int[] nums3=new int[nums1.length+nums2.length];
        int i=0,j=0,k=0;
        while(i<nums1.length && j<nums2.length){
            if(nums1[i]<nums2[j]){
                nums3[k++]=nums1[i++];
            }else{
                nums3[k++]=nums2[j++];
            }
        }
        while(i<nums1.length)
        nums3[k++]=nums1[i++];
        while(j<nums2.length)
        nums3[k++]=nums2[j++];
        int n=nums3.length;
        int mid=n/2;

        return (n%2==0) ? (nums3[mid]+nums3[mid-1])/2.0 : nums3[mid];
    }
}
