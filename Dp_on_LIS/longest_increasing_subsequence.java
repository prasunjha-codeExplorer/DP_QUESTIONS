package Dp_on_LIS;

public class longest_increasing_subsequence {
    //Memoization --> 
    public int solve(int[] nums,int ind,int[] t){
        //base case
        if(ind>=nums.length){return 0;}

        if(t[ind]!=-1){return t[ind];}
        int max=0;
        for(int i=ind+1; i<nums.length; i++){
            if(nums[i] > nums[ind]){
                int vl = 1 + solve(nums,i,t);
                max = Math.max(max,vl);
            }
        }
        return t[ind] = max;
    }
    public int lengthOfLIS(int[] nums) {
        int maxAns=1;
        int n = nums.length;
        int[] t = new int[n];
        // Arrays.fill(t,-1);
        // for(int i=0; i<nums.length; i++){
        //     int ans = 1 + solve(nums,i,t);
        //     maxAns = Math.max(maxAns,ans);
        // }
        // return maxAns;

        //Tabulation -->

        //Initialization 
        t[n-1] = 1;
        //code
        for(int i=n-2; i>=0; i--){
            int max=1;
            for(int j=i+1; j<n; j++){
                if(nums[j] > nums[i]){
                    int vl = 1 + t[j];
                    max = Math.max(max,vl);
                }
            }
            t[i] = max;
            maxAns = Math.max(t[i],maxAns);
        }
        return maxAns;
    }
}
