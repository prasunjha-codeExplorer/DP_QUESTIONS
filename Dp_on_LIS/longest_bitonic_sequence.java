package Dp_on_LIS;

public class longest_bitonic_sequence {
    public static int longestBitSeq(int[] t1,int[] t2){
        int maxLen=0;
        for(int i=0; i<t1.length; i++){
            if(t1[i]==1 || t2[i]==1){continue;} // Not even want only stricly increasing and not even wants strictly decreasing!
            int ans = t1[i] + t2[i] - 1;
            maxLen = Math.max(maxLen,ans);
        }
        return maxLen;
    }
    public static int LongestBitonicSequence(int n, int[] nums) {
        // code here
        int[] t1 = new int[n];
        int[] t2 = new int[n];
        //Initialization
        t1[0] = t2[n-1] = 1;
        //code
        for(int i=1; i<n; i++){
            int max = 1;
            for(int j=i-1; j>=0; j--){
                if(nums[i] > nums[j]){
                    int val = 1 + t1[j];
                    max = Math.max(max,val);
                }
            }
            t1[i] = max;
        }
        //code
        for(int i=n-2; i>=0; i--){
            int max = 1;
            for(int j=i+1; j<n; j++){
                if(nums[i] > nums[j]){
                    int val = 1 + t2[j];
                    max = Math.max(max,val);
                }
            }
            t2[i] = max;
        }
        return longestBitSeq(t1,t2);
    }
}
