// package dp1d;
import java.util.*;
public class frog_jump_with_k_distance{
    //Memoization -->
    public static int solve(int[] heights,int ind,int k,int[] t){
        //base case
        if(ind==heights.length-1){return 0;}
        if(t[ind]!=-1){return t[ind];}
        int n = heights.length;
        int min = Integer.MAX_VALUE;
        for(int i=1; i<=k; i++){
            if(i+ind < n){
                int val = Math.abs(heights[ind]-heights[i+ind]) + solve(heights,i+ind,k,t);
                min = Math.min(val,min);
            }
        }
        return t[ind] = min;
    }
    public static int frogJump(int[] heights, int k) {
        int n = heights.length;
        int[] t = new int[n];
        // Arrays.fill(t,-1);
        // return solve(heights,0,k,t);

        //Tabulation -->

        //Initialization
        t[n-1] = 0;
        //code
        for(int i=n-2; i>=0; i--){
            int min = Integer.MAX_VALUE;
            for(int j=1; j<=k; j++){
                if(i+j < n){
                    int val = Math.abs(heights[i] - heights[i+j]) + t[i+j];
                    min  = Math.min(min,val);
                }
            }
            t[i] = min;
        }
        return t[0];
    }
    public static void main(String[] args){
        int[] heights = {15,4,1,14,15};
        int k = 3;
        int ans = frogJump(heights,k);
        System.out.println(ans);
    }
}