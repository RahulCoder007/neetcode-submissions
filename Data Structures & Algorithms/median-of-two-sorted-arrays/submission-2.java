class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // int n = nums1.length;
        // int m = nums2.length;
        /**********O(n+m)log(n+m)**************/

        // int[] nums3=new int[n+m];

        // System.arraycopy(nums1,0,nums3,0,n);
        // System.arraycopy(nums2,0,nums3,n,m);

        // Arrays.sort(nums3);
        // System.out.println(Arrays.toString(nums3));
        // int mid=nums3.length/2;

        // return (nums3.length%2==0) ? (nums3[mid]+nums3[mid-1])/2.0 : nums3[mid];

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

        /**********Olog(n+m)**************/
        int n1 = nums1.length;
        int n2 = nums2.length;
        if (n1 > n2)
            return findMedianSortedArrays(nums2, nums1);

        int l = 0, h = n1;

        while (l <= h) {
            int m1 = l + (h - l) / 2; // choose mid from arr1
            int m2 = ((n1 + n2 + 1) / 2)- m1; // choose mid from (arr1+arr2) - length of chosen items from arr1 which is till m1===>remaining items to be chosen from arr2

            int l1 = (m1 == 0) ? Integer.MIN_VALUE : nums1[m1 - 1];
            int r1 = (m1 == nums1.length) ? Integer.MAX_VALUE : nums1[m1];
            int l2 = (m2==0)? Integer.MIN_VALUE : nums2[m2-1];
            int r2 = (m2==nums2.length) ? Integer.MAX_VALUE : nums2[m2];
            //check if the combination is right or not
            if(l2<=r1 && l1<=r2){
                //find median
                if((n1 + n2)%2==0){
                    return (Integer.max(l1,l2) + Integer.min(r1,r2))/2.0;
                }else{
                    return Integer.max(l1,l2);
                }
            }
            //make adjustment correct the combination of chosen items again
            else if(l2>r1){
                //too less items taken from num1
                l=m1+1;
            }else{
                //(l1>r2) //too many items taken from num1
                h=m1-1;
            }
        }
        return 0.0;
    }
}
