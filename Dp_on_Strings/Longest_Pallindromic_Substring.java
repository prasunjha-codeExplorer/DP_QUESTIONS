package Dp_on_Strings;

public class Longest_Pallindromic_Substring {
    public String longestPalindrome(String s) {
        int n = s.length();
        int ind1=0,ind2=0;
        int max=0;
        //for Odd
        for(int i=0; i<n; i++){
            int cnt=1;
            int idx1 = i-1;
            int idx2 = i+1;
            while(idx1>=0 && idx2<n && s.charAt(idx1)==s.charAt(idx2)){
                idx1--;idx2++;
                cnt+=2;
            }
            if(max < cnt){
                ind1=idx1+1;
                ind2=idx2;
                max = cnt;
            }
        }

        //for Even
        for(int i=0; i<n; i++){
            int cnt=0;
            int idx1=i;
            int idx2=i+1;
            while(idx1>=0 && idx2<n && s.charAt(idx1)==s.charAt(idx2)){
                idx1--;idx2++;
                cnt+=2;
            }
            if(max < cnt){
                ind1=idx1+1;
                ind2=idx2;
                max = cnt;
            }
        }
        return s.substring(ind1,ind2);
}
     public static void main(String[] args){
        Longest_Pallindromic_Substring obj = new Longest_Pallindromic_Substring();
        String s = "babad";
        System.out.println(obj.longestPalindrome(s));
     }
}
