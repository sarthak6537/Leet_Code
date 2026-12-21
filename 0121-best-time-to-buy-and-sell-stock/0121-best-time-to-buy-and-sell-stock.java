class Solution {
    public int maxProfit(int[] prices) {
    //     int minPrice = Integer.MAX_VALUE;
    //     int maxProfit = 0;

    //     for(int i = 0; i < prices.length; i++) {
    //   minPrice =  Math.min(minPrice, prices[i]);
    // maxProfit = Math.max(maxProfit, prices[i] - minPrice);
    //     }
        
    //     return maxProfit;




        // int minprice = Integer.MAX_VALUE;
        // int maxprofit = 0;

        // for(int i=0; i<prices.length; i++){
        //     minprice = Math.min(minprice , prices[i]);
        //     maxprofit = Math.max(maxprofit, prices[i]- minprice);
        // }
        // return maxprofit;















        int minprice = Integer.MAX_VALUE;
        int maxprofit = 0;

        for(int i=0; i< prices.length; i++){
         minprice = Math.min(minprice , prices[i] );
         maxprofit = Math.max(maxprofit, prices[i] - minprice);
        }
        return maxprofit;
    }
}