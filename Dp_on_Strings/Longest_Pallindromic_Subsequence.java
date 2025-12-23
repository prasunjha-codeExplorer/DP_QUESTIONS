package Dp_on_Strings;

public class Longest_Pallindromic_Subsequence {
    //Memoizaton -->
    public int solve(String s1,String s2,int m,int n,int[][] t){
        //Base case
        if(m==0 || n==0){return 0;}
        if(t[m][n]!=-1){return t[m][n];}
        if(s1.charAt(m-1)==s2.charAt(n-1)){
            return t[m][n] = 1 + solve(s1,s2,m-1,n-1,t);
        }
        return t[m][n] = Math.max(solve(s1,s2,m,n-1,t),solve(s1,s2,m-1,n,t));
    }
    public String reverse(String s1){
        char[] temp = s1.toCharArray();
        int i=0,j=s1.length()-1;
        while(i<j){
            char t = temp[i];
            temp[i] = temp[j];
            temp[j] = t;
            i++;j--;
        }
        return new String(temp);
    }
    public int longestPalindromeSubseq(String s1) {
        int n = s1.length();
        int[][] t = new int[n+1][n+1];
        // for(int i=0; i<n+1; i++){
        //     Arrays.fill(t[i],-1);
        // }
        String s2 = reverse(s1);
        // return solve(s1,s2,n,n,t);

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
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    t[i][j] = 1 + t[i-1][j-1];
                }else{
                    t[i][j] = Math.max(t[i][j-1],t[i-1][j]);
                }
            }
        }
        return t[n][n];
    }
    public static void main(String[] args){
        Longest_Pallindromic_Subsequence obj = new Longest_Pallindromic_Subsequence();
        String s1 = "bbabcbcab";
        System.out.println(obj.longestPalindromeSubseq(s1));
    }
}
