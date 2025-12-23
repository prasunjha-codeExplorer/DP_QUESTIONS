// package dp1d;
public class House_robber2 {
    //Memoization -->
    public int solve(int[] nums,int ind,int parent,int[][] t){
        //base case
        if(ind >= nums.length){return 0;}
        if(ind==nums.length-1){
            if(parent==0){return 0;}
            return nums[ind];
        }
        if(t[ind][parent]!=-1){return t[ind][parent];}

        int take = nums[ind] + solve(nums,ind+2,parent,t);
        int notTake = 0 + solve(nums,ind+1,parent,t);

        return t[ind][parent] =  Math.max(take,notTake);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1){return nums[0];}
        // int[][] t = new int[n][2];
        int[] t1 = new int[n+1];
        int[] t2 = new int[n+1];
        // for(int i=0; i<n; i++){
        //     Arrays.fill(t[i],-1);
        // }
        // int max1 = solve(nums,0,0,t);
        // int max2 = solve(nums,1,1,t);
        // return Math.max(max1,max2);

        //Tabulation --> 

        //Initialization -->
        int maxProfit = nums[n-1];
        t1[n] = t2[n] = 0;
        t1[n-1] = nums[n-1];
        t2[n-1] = 0;
        //code
        //with considering the last cell
        for(int i=n-2; i>0; i--){
            int take = nums[i] + t1[i+2];
            int notTake = 0 + t1[i+1];
            t1[i] = Math.max(take,notTake);
            maxProfit = Math.max(maxProfit,t1[i]);
        }
        //without considering the last cell ,as cell 0 is adjacent to the last cell
        for(int i=n-2; i>=0; i--){
            int take = nums[i] + t2[i+2];
            int notTake = 0 + t2[i+1];
            t2[i] = Math.max(take,notTake);
            maxProfit = Math.max(maxProfit,t2[i]);
        }
        return maxProfit;
    }
    public static void main(String[] args){
        House_robber2 obj = new House_robber2();
        int[] nums = {1,4,3,2,6};
        int ans = obj.rob(nums);
        System.out.println(ans);
    }
}
