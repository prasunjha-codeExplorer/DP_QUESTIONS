package Dp_on_Stocks;
import java.util.*;
class buy_sell_stock1 {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int profit = 0;
        int buy = prices[0];
        for(int i=1; i<n; i++){
            if(buy > prices[i]){
                buy = prices[i];
            }else{
                profit = Math.max(profit,prices[i]-buy);
            }
        }
        return profit;
    }
}