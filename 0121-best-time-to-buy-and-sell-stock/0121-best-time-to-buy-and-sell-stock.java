class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit =0;
        int minprice = prices[0];

        for(int j = 1 ; j< prices.length;j++){
            int profit = prices[j] - minprice;

            if(profit > maxprofit){
                     maxprofit = profit;
            }

            if(minprice > prices[j]){
                minprice = prices[j];
            }
        }
        return maxprofit;   
    }
}