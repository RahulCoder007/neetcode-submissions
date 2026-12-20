class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
       
        int max=piles[0];
            for(int p:piles)
            max=Math.max(max,p);


    int low=1, high=max; //range[l....high]
     int res=max;

    while(low<=high){
        int mid=low+(high-low)/2;
        long totH=0;
        for(int p: piles){
            totH+=Math.ceil((double)p/mid);
        }
        
        if(totH<=h){
            res=mid;
            high=mid-1;
        }else{
            low=mid+1;
        }
    }

        return res;
     

    }
}
