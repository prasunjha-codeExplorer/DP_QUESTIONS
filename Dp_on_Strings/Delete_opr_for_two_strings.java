package Dp_on_Strings;

public class Delete_opr_for_two_strings {
    //Memoization -->
    public int solve(String word1,String word2,int n,int m,int[][] t){
        //Base case
        if(n==0 || m==0){return 0;}
        if(t[n][m]!=-1){return t[n][m];}

        if(word1.charAt(n-1)==word2.charAt(m-1)){
            return t[n][m] = 1 + solve(word1,word2,n-1,m-1,t);
        }
         return t[n][m] = Math.max(solve(word1,word2,n,m-1,t),solve(word1,word2,n-1,m,t));
    }
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        int[][] t = new int[n+1][m+1];
        // for(int i=0; i<n+1; i++){
        //     Arrays.fill(t[i],-1);
        // }
        // int len = solve(word1,word2,n,m,t);
        // return (n-len) + (m-len);

        //Tabulation -->
        //Initialization -->
        for(int i=0; i<m+1; i++){
            t[0][i] = 0;
        }
        for(int i=0; i<n+1; i++){
            t[i][0] = 0;
        }
        //code
        for(int i=1; i<n+1; i++){
            for(int j=1; j<m+1; j++){
                if(word1.charAt(i-1)==word2.charAt(j-1)){
                    t[i][j] = 1 + t[i-1][j-1];
                }else{
                    t[i][j] = Math.max(t[i][j-1],t[i-1][j]);
                }
            }
        }
        int len = t[n][m];
        return (n-len) + (m-len);
    }
    public static void main(String[] args){
        Delete_opr_for_two_strings obj = new Delete_opr_for_two_strings();
        String word1 = "sea";
        String word2 = "eat";
        System.out.println(obj.minDistance(word1, word2));
    }
}    