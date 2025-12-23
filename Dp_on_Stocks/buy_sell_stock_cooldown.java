package Dp_on_Stocks;

import java.util.Arrays;

public class buy_sell_stock_cooldown {
    class Solution {
    //Memoized Code -->
    public int solve(int[] prices,int ind,int buy,int[][] t){
        //base case
        if(ind>=prices.length){return 0;}
        
        if(t[ind][buy]!=-1){return t[ind][buy];}
        int profit=0;
        if(buy==0){
            int by = (-prices[ind]) + solve(prices,ind+1,1,t);
            int notby = 0 + solve(prices,ind+1,0,t);
            profit = Math.max(by,notby);

        }else{
            int sell = (prices[ind]) + solve(prices,ind+2,0,t);
            int notsell = 0 + solve(prices,ind+1,1,t);
            profit = Math.max(sell,notsell);
        }
        return t[ind][buy] = profit;
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] t = new int[n+2][2];
        // for(int i=0; i<n+1; i++){
        //     Arrays.fill(t[i],-1);
        // }
        // return solve(prices,0,0,t);

        //Initialization --> 
        t[n+1][0] = t[n+1][1] = 0;
        t[n][0] = t[n][1] = 0;

        //code
        for(int i=n-1; i>=0; i--){
            for(int j=0; j<2; j++){
                if(j==0){
                    t[i][j] = Math.max(-prices[i] + t[i+1][1], 0 + t[i+1][0]);
                }else{
                    t[i][j] = Math.max(prices[i] + t[i+2][0] , 0 + t[i+1][1]);
                }
            }
        }
        return t[0][0];
    }
}
}

