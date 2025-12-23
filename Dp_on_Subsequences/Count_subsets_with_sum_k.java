package Dp_on_Subsequences;

public class Count_subsets_with_sum_k {
    // Function to calculate the number of subsets with a given sum
    
    //Memoization -->
    public int solve(int[] nums,int ind,int target,int[][] t){
        //Base case
        if(target==0){return 1;}
        if(ind<0){return 0;}
        if(t[ind][target]!=-1){return t[ind][target];}
        int pick=0;
        if(nums[ind]<=target){
            pick = solve(nums,ind-1,target-nums[ind],t);
        }
        int notPick = solve(nums,ind-1,target,t);
        
        return t[ind][target] = (pick+notPick);
    }
    public int perfectSum(int[] nums, int target) {
        // code here
        int n = nums.length;
        int[][] t = new int[n+1][target+1];
        // for(int i=0; i<n+1; i++){
        //     Arrays.fill(t[i],-1);
        // }
        int cnt=0;
        for(int i=0; i<n; i++){
            if(nums[i]==0){
                cnt++;
                nums[i] = target+1;
            }
        }
        // int ans = solve(nums,n-1,target,t);
        // return ans * (int)Math.pow(2,cnt);
        
        //Tabulation -->
        
        //Initialization
        for(int i=0; i<n+1; i++){
            for(int j=0; j<target+1; j++){
                if(i==0){t[i][j] = 0;} // Array becomes empty
                if(j==0){t[i][j] = 1;} // Target becomes 0
            }
        }
        //code
        for(int i=1; i<n+1; i++){
            for(int j=0; j<target+1; j++){
                int pick=0,notPick=0;
                if(nums[i-1]<=j){
                    pick = t[i-1][j-nums[i-1]];
                }
                notPick = t[i-1][j];
                t[i][j] = (pick+notPick);
            }
        }
        return t[n][target] * (int)Math.pow(2,cnt);
    }
}
