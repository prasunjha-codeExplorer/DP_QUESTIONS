package Dp_on_LIS;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class print_largest_divisible_subset {
    
    // To print the list -->
    public List<Integer> printAns(int[] nums,int[] t,int ind){
        List<Integer> list = new ArrayList<>();
        list.add(nums[ind]);
        int prev = nums[ind];
        int maxVal = t[ind]-1;
        for(int i=ind+1; i<t.length; i++){
            if(t[i]==maxVal && nums[i]%prev==0){
                list.add(nums[i]);
                prev = nums[i];
                maxVal-=1;
            }
     }
     return list;
    }

    //Memoization -->
    public int solve(int[] nums,int ind,int[] t){
        //base case
        if(ind==nums.length){return 0;}

        if(t[ind]!=0){return t[ind];}
        int max=0;
        for(int i=ind+1; i<nums.length; i++){
            if(nums[i]%nums[ind]==0){
                int val = 1 + solve(nums,i,t);
                max = Math.max(max,val);
            }
        }
        return t[ind] = max;
    }
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int[] t = new int[n];
        // for(int i=0; i<n; i++){
        //     t[i] = 1 + solve(nums,i,t);
        //     if(max < t[i]){
        //         max = t[i];
        //         ind=i;
        //     }
        // }
        // return printAns(nums,t,ind);

        //Tabulation -->
        //Initialization
        t[n-1] = 1;
        int maxInd=0;
        int index=0;
        //code
        for(int ind=n-2; ind>=0; ind--){
            int max = 1;
            for(int i=ind+1; i<nums.length; i++){
                if(nums[i]%nums[ind]==0){
                    int val = 1 + t[i];
                    max = Math.max(max,val);
                }
            }
            t[ind] = max;
            if(maxInd < t[ind]){
                maxInd = t[ind];
                index = ind;
            }
        }
        return printAns(nums,t,index);
    }
}
