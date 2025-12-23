package Dp_on_Subsequences;

public class Partition_equal_subset_sum {
    //Memoization -->
    public boolean solve(int[] nums,int ind,int target,int[][] t){
        //Base case
        if(target==0){return true;}
        if(ind<0){return false;}
        if(t[ind][target]!=-1){
            if(t[ind][target]==1){return true;}
            return false;
        }
        boolean pick = false, notPick = false;
        if(nums[ind]<=target){
            pick = solve(nums,ind-1,target-nums[ind],t);
        }
        notPick = solve(nums,ind-1,target,t);

        boolean ans = (pick || notPick);
        if(ans){t[ind][target]=1;}
        else{t[ind][target]=0;}

        return ans;
    }
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int i=0; i<n; i++){
            sum+=nums[i];
        }
        if(sum%2!=0){return false;}
        int target = sum/2;
        boolean[][] t = new boolean[n+1][target+1];
        // for(int i=0; i<n; i++){
        //     Arrays.fill(t[i],-1);
        // }
        // return solve(nums,n-1,target,t);

        //Tabulation -->

        //Initialization 
        for(int i=0; i<n+1; i++){
            for(int j=0; j<target+1; j++){
                if(i==0){t[i][j] = false;} // when target is > 0 and array becomes empty
                if(j==0){t[i][j] = true;} // when target becomes 0, array found
            }
        }
        //code
        for(int i=1; i<n+1; i++){
            for(int j=1; j<target+1; j++){
                boolean pick=false, notPick=false;
                if(nums[i-1]<=j){
                    pick = t[i-1][j-nums[i-1]];
                }
                notPick = t[i-1][j];

                t[i][j] = (pick || notPick);
            }
        }
        return t[n][target];
    }
}
