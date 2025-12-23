package Dp_on_Strings;

public class Edit_Distance {
    //Memoization -->
    public int solve(String word1,String word2,int i,int j,int[][] t){
       //Base case
       if(i<0){return j+1;}
       if(j<0){return i+1;}
       if(t[i][j]!=-1){return t[i][j];}

       if(word1.charAt(i)==word2.charAt(j)){
        return t[i][j] = solve(word1,word2,i-1,j-1,t);
       }
       int ins = 1 + solve(word1,word2,i,j-1,t);
       int del = 1 + solve(word1,word2,i-1,j,t);
       int replace = 1 + solve(word1,word2,i-1,j-1,t);

       int min = Math.min(ins,del);
       return t[i][j] = Math.min(min,replace);
    }
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        int[][] t = new int[n+1][m+1];
        // for(int i=0; i<n; i++){
        //     Arrays.fill(t[i],-1);
        // }
        // return solve(word1,word2,n-1,m-1,t);

        //Tabulation -->
        //Initialization -->
        for(int i=0; i<m+1; i++){
            t[0][i] = i;
        }
        for(int i=0; i<n+1; i++){
            t[i][0] = i;
        }
        //code
        for(int i=1; i<n+1; i++){
            for(int j=1; j<m+1; j++){
                if(word1.charAt(i-1)==word2.charAt(j-1)){
                    t[i][j] = t[i-1][j-1];
                }else{
                    int ins = 1 + t[i][j-1];
                    int del = 1 + t[i-1][j];
                    int replace = 1 + t[i-1][j-1];

                    int min = Math.min(ins,del);
                    t[i][j] = Math.min(min,replace);
                }
            }
        }
        return t[n][m];
    }
}
