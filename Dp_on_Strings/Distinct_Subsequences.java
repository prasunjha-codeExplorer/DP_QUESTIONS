package Dp_on_Strings;

public class Distinct_Subsequences {
    //Memoization -->
    public static int solve(String s,String t,int i,int j,int[][] dp){
        //Base case
        if(j<0){return 1;}
        if(i<0){return 0;}
        if(dp[i][j]!=-1){return dp[i][j];}

        if(s.charAt(i)==t.charAt(j)){
            return dp[i][j] = solve(s,t,i-1,j-1,dp) + solve(s,t,i-1,j,dp);
        }
        return dp[i][j] = solve(s,t,i-1,j,dp);
    }
    public static int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();
        int[][] dp = new int[n+1][m+1];
        // for(int i=0; i<n; i++){
        //     Arrays.fill(dp[i],-1);
        // }
        // return solve(s,t,n-1,m-1,dp);

        //Tabulation -->
        //Initialization -->
        for(int i=0; i<n+1; i++){
            dp[i][0] = 1;
        }
        for(int i=1; i<m+1; i++){
            dp[0][i] = 0;
        }
        //code
        for(int i=1; i<n+1; i++){
            for(int j=1; j<m+1; j++){
                if(s.charAt(i-1)==t.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1] + dp[i-1][j];
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][m];
    }
    public static void main(String[] args){
        String s = "rabbbit";
        String t = "rabbit";
        System.out.println(numDistinct(s, t));
    }
}
