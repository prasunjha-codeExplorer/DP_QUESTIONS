// package dp1d;
public class House_robber {
    //Memoization -->
    public static int solve(int[] nums,int ind,int n,int[] t){
        //base case
        if(ind >= n){return 0;}
        if(ind==n-1){return nums[ind];}
        if(t[ind]!=-1){return t[ind];}
        int take = nums[ind] + solve(nums,ind+2,n,t);
        int notTake = 0 + solve(nums,ind+1,n,t);

        return t[ind] =  Math.max(take,notTake);
    }
    public static int rob(int[] nums) {
        int n = nums.length;
        int[] t = new int[n+1];
        // Arrays.fill(t,-1);
        // return solve(nums,0,n,t);   

        //Tabulation --> 

        //Initialization
        t[n-1] = nums[n-1];
        //code
        for(int i=n-2; i>=0; i--){
            int take = nums[i] + t[i+2];
            int notTake = 0 + t[i+1];
            t[i] = Math.max(take,notTake);
        }
        return t[0];
    }
public static void main(String[] args){
    int[] nums = {1,2,3,1};
    int ans = rob(nums);
    System.out.println(ans);
}
}
