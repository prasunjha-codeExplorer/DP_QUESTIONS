package Dp_on_LIS;

import java.util.Arrays;
import java.util.Comparator;

public class longest_string_chain {
    public boolean checkOrder(String s1,String s2){
        int i=0;
        int j=0;
        while(i<s1.length() && j<s2.length()){
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(j);
            if(c1!=c2){
                j++;
            }else{
                i++; j++;
            }
        }
        return (i==s1.length());
    }

    //Memoization -->
    public int solve(String[] words,int ind,int[] t){
        //base case
        if(ind==words.length){return 0;}

        if(t[ind]!=0){return t[ind];}
        int max = 0;
        for(int i=ind+1; i<words.length; i++){
            String s1 = words[ind];
            String s2 = words[i];
            int len = s2.length() - s1.length();
            if(len==1){
                boolean flag = checkOrder(s1,s2);
              if(flag){
                int val = 1 + solve(words,i,t);
                max = Math.max(max,val);
              }
            }
        }
        return t[ind] = max;
    }
    public int longestStrChain(String[] words) {
        Arrays.sort(words, Comparator.comparingInt(String::length)); // sort the array on the basis of their lengths in increasing order!
        int[] t = new int[words.length];
        int n = words.length;
        int maxLen = 0;
        // for(int i=0; i<words.length; i++){
        //     t[i] = 1 + solve(words,i,t);
        //     maxLen = Math.max(t[i],maxLen);
        // }

        //Tabulation -->
        //Initialization -->
        t[n-1] = 1;
        //code
        for(int ind=words.length-1; ind>=0; ind--){
            int max = 1;
            for(int i=ind+1; i<words.length; i++){
                String s1 = words[ind];
                String s2 = words[i];
                int len = s2.length() - s1.length(); // As to differ by exactly one character ,len(s2) > len(s1)
                if(len==1){
                    boolean flag = checkOrder(s1,s2);
                    if(flag){
                        int val = 1 + t[i];
                        max = Math.max(max,val);
                    }
                }
            }
            t[ind] = max;
            maxLen = Math.max(t[ind],maxLen);
        }
        return maxLen;
    }
}
