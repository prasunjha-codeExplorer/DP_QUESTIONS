package Dp_on_Strings;

public class Shortest_Common_Supersequence {
    public static String reverse(String s){
        char[] temp = s.toCharArray();
        int i=0; 
        int j=temp.length-1;
        while(i<j){
            char t = temp[i];
            temp[i] = temp[j];
            temp[j] = t;
            i++;j--;
        }
        return new String(temp);
    }
    public static String printAns(String str1,String str2,int[][] t){
        int i=str1.length();
        int j=str2.length();
        StringBuilder ans = new StringBuilder();
        while(i!=0 && j!=0){
            if(str1.charAt(i-1)==str2.charAt(j-1)){
                ans.append(str1.charAt(i-1));
                i--;j--;
            }else{
                if(t[i][j-1] >= t[i-1][j]){
                    ans.append(str2.charAt(j-1));
                    j--;
                }else{
                    ans.append(str1.charAt(i-1));
                    i--;
                }
            }
        }
        while(i!=0){
            ans.append(str1.charAt(i-1));
            i--;
        }while(j!=0){ans.append(str2.charAt(j-1)); j--;}

        String s = ans+"";
        return reverse(s);
    }
    public static String shortestCommonSupersequence(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        int[][] t = new int[n+1][m+1];

        //Tabulation -->
        //Initialization -->
        for(int i=0; i<n+1; i++){
            for(int j=0; j<m+1; j++){
                if(i==0 || j==0){t[i][j] = 0;}
            }
        }
        //code
        for(int i=1; i<n+1; i++){
            for(int j=1; j<m+1; j++){
                if(str1.charAt(i-1)==str2.charAt(j-1)){
                    t[i][j] = 1 + t[i-1][j-1];
                }else{
                    t[i][j] = Math.max(t[i][j-1],t[i-1][j]);
                }
            }
        }
        return printAns(str1,str2,t);
    }
    public static void main(String[] args){
        String str1 = "abac";
        String str2 = "cab";
        System.out.println(shortestCommonSupersequence(str1, str2));
    }
}
