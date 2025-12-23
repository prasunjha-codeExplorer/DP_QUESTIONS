package Dp_on_Stocks;

import java.util.Arrays;

public class buy_sell_stock3 {

       // MEMOIZATION --> 
    public int solve(int[] prices,int ind,int buy,int k,int[][][] t){
        //base case
        if(k==2){return 0;}
        if(ind==prices.length){return 0;}
        int profit=0;
        if(t[ind][buy][k]!=-1){return t[ind][buy][k];}
        if(buy==0){
            int by = (-prices[ind]) + solve(prices,ind+1,1,k,t);
            int notby = 0 + solve(prices,ind+1,0,k,t);
            profit = Math.max(by,notby);
        }else{
            int sell = prices[ind] + solve(prices,ind+1,0,k+1,t);
            int notsell = 0 + solve(prices,ind+1,1,k,t);
            profit = Math.max(sell,notsell);
        }
        return t[ind][buy][k] = profit;
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        if(n==1){return 0;}
        int[][][] t = new int[n+1][2][3];
        for(int i=0; i<n+1; i++){
            for(int j=0; j<2; j++){
                Arrays.fill(t[i][j],-1);
            }
        }
        return solve(prices,0,0,0,t);
    }
}
