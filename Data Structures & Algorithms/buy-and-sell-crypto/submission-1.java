class Solution {
    public int maxProfit(int[] prices) {
        if(prices== null || prices.length < 2){
            return 0;
        }
        int max = 0;
        int maxPriceSoFar = prices[prices.length - 1];

        for(int i =prices.length -2; i>=0;i--){
            max = Math.max(max,maxPriceSoFar - prices[i]);
            maxPriceSoFar = Math.max(maxPriceSoFar, prices[i]);
        }
        return max;
    }
}
