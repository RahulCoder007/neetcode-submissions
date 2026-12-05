class Solution {
    public int trap(int[] height) {
        int n=height.length;
        if(n<2) return 0;
        int sum=0;

    //    int[] maxLeft=new int[n];
    //     int[] maxRight=new int[n];
    //     //wt[i]=min(maxLeft,maxRight)-h[i]
    //     int wt[]=new int[n];
    //     maxLeft[0]=height[0];
    //     for(int i=1;i<n;i++){
    //         maxLeft[i]=Math.max(maxLeft[i-1],height[i]);
    //     }
    //     maxRight[n-1]=height[n-1];
    //     for(int j=n-2;j>=0;j--){
    //         maxRight[j]=Math.max(maxRight[j+1],height[j]);
    //     }
    //     for(int i=0;i<n;i++){
    //     //    wt[i]=Math.min(maxLeft[i],maxRight[i])-height[i];
    //    sum+= Math.min(maxLeft[i],maxRight[i])-height[i];
           
    //     }
    //     // int sum=0;
    //     // for(int num: wt)
    //     // sum+=num;

    //     return sum;


        /**********2-pointer sp(n)*********/
        int l=0, r=n-1;
        int lMax=height[0], rMax=height[n-1];

        while(l<r){
            if(lMax<rMax){
                l++;
                lMax=Math.max(lMax,height[l]);
                sum+=lMax-height[l];
            }else{
                r--;
                rMax=Math.max(rMax,height[r]);
                sum+=rMax-height[r];

            }
        }
        return sum;
    }
}
