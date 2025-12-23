
// User function Template for Java
    public class frog_jump {
    //Memoization -->
    public int solve(int[] height,int ind,int[] t){
        //base case
        if(ind==height.length-1){return 0;}
        if(t[ind]!=0){return t[ind];}
        int n = height.length;
        int oneStep = Math.abs(height[ind]-height[ind+1]) + solve(height,ind+1,t);
        int twoStep = (ind+2)<n ? Math.abs(height[ind]-height[ind+2]) + solve(height,ind+2,t) : Integer.MAX_VALUE;
        
        return t[ind] = Math.min(oneStep,twoStep);
    }
    int minCost(int[] height) {
        // code here
        int n = height.length;
        int[] t = new int[n];
        // return solve(height,0,t);
        
        //Tabulation -->
        
        //Initialization
        t[n-1] = 0;
        // code
        for(int i=n-2; i>=0; i--){
            int oneStep = Math.abs(height[i]-height[i+1]) + t[i+1];
            int twoStep = (i+2)<n ? Math.abs(height[i]-height[i+2]) + t[i+2] : Integer.MAX_VALUE;
            
            t[i] = Math.min(oneStep,twoStep);
        }
        // return t[0];
        
        // Space Optimization
        int oneStep = height[n-1];
        int twoStep = Integer.MAX_VALUE;
        height[n-1] = 0;
        for(int i=n-2; i>=0; i--){
            int currEle = height[i];
            int val1 = Math.abs(currEle - oneStep) + height[i+1];
            int val2 = (i+2)<n ? Math.abs(currEle - twoStep) + height[i+2] : Integer.MAX_VALUE;
            twoStep = oneStep;
            oneStep = currEle;
            height[i] = Math.min(val1,val2);
        }
        return height[0];
    }
        
}