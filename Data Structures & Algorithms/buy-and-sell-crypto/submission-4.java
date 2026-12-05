class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        //check if decreasing arr=>profit=0
        // boolean isDecr=true;
        // for(int i=0;i<n-1;i++){
        //     if(prices[i]<prices[i+1]){
        //          isDecr=false;
        //          break;
        //     }
                
        // }
        // if(isDecr) 
        // return 0;
        // //calc profit for each element
        // int profit=0, maxProfit=0;
        // for(int i=0;i<n-1;i++){
        //     for(int j=i+1;j<n;j++){
        //         profit=prices[j]-prices[i];
        //         maxProfit=Math.max(profit,maxProfit);
        //     }
        // }
        // return maxProfit;

        /*********************O(n)**************************/

            int l=0, r=1;
            int maxProfit=0;

            while(r<n){
                if(prices[l]<prices[r]){
                    int profit = prices[r]-prices[l];
                    maxProfit=Math.max(profit,maxProfit);
                    r++;

                }else{
                    // l++; //prices=[5,1,5,6,7,1,10]
                    // r++;
                    l=r;
                    r++;
                }
                
            }
            return maxProfit;


    }
}
