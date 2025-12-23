package Dp_on_Subsequences;

public class Rod_Cutting {
    //Memoization -->
    public static int solve(int[] price,int ind,int n,int[][] t){
        //Base case
        if(n==0){return 0;}
        if(ind<0){return 0;}
        if(t[ind][n]!=-1){return t[ind][n];}
        
        if((ind+1)<=n){
            return t[ind][n] = Math.max(price[ind] + solve(price,ind,n-(ind+1),t),solve(price,ind-1,n,t));
        }
        return t[ind][n] = solve(price,ind-1,n,t);
    }
    public static int cutRod(int[] price) {
        // code here
        int n = price.length;
        int[][] t = new int[n+1][n+1];
        // for(int i=0; i<n; i++){
        //     Arrays.fill(t[i],-1);
        // }
        // return solve(price,n-1,n,t);
        
        //Tabulation -->
        //Initialization -->
        for(int i=0; i<n+1; i++){
            for(int j=0; j<n+1; j++){
                if(i==0 || j==0){t[i][j] = 0;}
            }
        }
        //code
        for(int i=1; i<n+1; i++){
            for(int j=1; j<n+1; j++){
                if(i<=j){
                    t[i][j] = Math.max(price[i-1] + t[i][j-i] , t[i-1][j]);
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        return t[n][n];
    }
    public static void main(String[] args){
        int[] price = {1,5,8,9,10,17,17,20};
        System.out.println(cutRod(price));
    }
}
