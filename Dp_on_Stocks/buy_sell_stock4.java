package Dp_on_Stocks;

import java.util.Arrays;

public class buy_sell_stock4 {
    public int solve(int[] prices,int ind,int buy,int k,int cap,int[][][] t){
        //base case
        if(cap==k){return 0;}
        if(ind==prices.length){return 0;}

        if(t[ind][buy][cap]!=-1){return t[ind][buy][cap];}
        int profit=0;
        if(buy==0){
            int by = (-prices[ind]) + solve(prices,ind+1,1,k,cap,t);
            int notby = 0 + solve(prices,ind+1,0,k,cap,t);
            profit = Math.max(by,notby);
        }else{
            int sell = prices[ind] + solve(prices,ind+1,0,k,cap+1,t);
            int notsell = 0 + solve(prices,ind+1,1,k,cap,t);
            profit = Math.max(sell,notsell);
        }
        return t[ind][buy][cap] = profit;
    }
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int[][][] t = new int[n+1][2][k+1];
        for(int i=0; i<n+1; i++){
            for(int j=0; j<2; j++){
                Arrays.fill(t[i][j],-1);
            }
        }
        return solve(prices,0,0,k,0,t);
    }
}
