package Dp_on_LIS;

public class number_of_LIS {
    public int solve(int[] t,int[] cnt,int maxLen){
        int ans=0;
        for(int i=0; i<t.length; i++){
            if(t[i] == maxLen){ans+=cnt[i];}
        }
        return ans;
    }
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        int[] t = new int[n];
        int[] cnt = new int[n];
        int maxLen=1;
        //Initialzation
        t[0] = 1;
        cnt[0] = 1;
        //code
        for(int i=1; i<n; i++){
            int max = 1;
            cnt[i] = 1;
            for(int j=i-1; j>=0; j--){
                if(nums[i] > nums[j]){
                    int val = 1 + t[j];
                    if(max == val){cnt[i]+=cnt[j];}
                    else if(val > max){
                        max = val;
                        cnt[i]=cnt[j];
                    }
                }
            }
            t[i] = max;
            maxLen = Math.max(max,maxLen);
        }
        return solve(t,cnt,maxLen);
    }
}
