class Solution {
    public int maxProfit(int[] prices) {
        // int left = 0;
        // int right = 1;

        // int result = 0;

        // while(right<prices.length){
        //     int profit = 0;
        //     if(prices[right] > prices[left]){
        //         profit = prices[right] - prices[left];
        //         result = Math.max(result, profit);
        //     }else{
        //         left = right;
        //     }
        //     right++;
        // }

        // return result;



















        // Second Try
        int profit = 0;
        int size = prices.length;
        int right = 0;

        for(int left = 0;left<size; left++){
            right = left+1;  
            while(right < size){
                profit = Math.max(profit, (prices[right] - prices[left]));
                right++;
            }   
        }

        if(profit < 0){
            profit = 0;
        }

        return profit;

    }

}