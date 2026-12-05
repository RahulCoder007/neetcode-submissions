class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        //check if decreasing arr=>profit=0
        boolean isDecr=true;
        for(int i=0;i<n-1;i++){
            if(prices[i]<prices[i+1]){
                 isDecr=false;
                 break;
            }
                
        }
        if(isDecr) 
        return 0;
        //calc profit for each element
        int profit=0, maxProfit=0;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                profit=prices[j]-prices[i];
                maxProfit=Math.max(profit,maxProfit);
            }
        }
        return maxProfit;

    }
}
