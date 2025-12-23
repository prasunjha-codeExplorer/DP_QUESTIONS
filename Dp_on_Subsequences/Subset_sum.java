package Dp_on_Subsequences;

public class Subset_sum {
    //Memoization -->
    public static boolean solve(int[] arr,int ind,int target,int[][] t){
        //Base case
        if(target==0){return true;}
        if(ind<0){return false;}
        if(t[ind][target]!=-1){
            if(t[ind][target]==1){return true;}
            return false;
        }
        boolean pick=false,notPick=false;
        if(arr[ind]<=target){
            pick = solve(arr,ind-1,target-arr[ind],t);
        }
        notPick = solve(arr,ind-1,target,t);
        boolean ans = (pick || notPick);
        if(ans){t[ind][target] = 1;}
        else{t[ind][target] = 0;}
        return ans;
    }
    public static Boolean isSubsetSum(int arr[], int sum) {
        // code here
        int n = arr.length;
       boolean[][] t = new boolean[n+1][sum+1];
        // for(int i=0; i<n; i++){
        //     Arrays.fill(t[i],-1);
        // }
        // return solve(arr,n-1,sum,t);
        
        //Tabulation -->
        
        //Initialization
        for(int i=0; i<n+1; i++){
            for(int j=0; j<sum+1; j++){
                if(i==0){t[i][j] = false;} //when array is empty
                if(j==0){t[i][j] = true;} //when target reaches to 0
            }
        }
        //code
        for(int i=1; i<n+1; i++){
            for(int j=1; j<sum+1; j++){
                boolean pick=false , notPick=false;
                if(arr[i-1]<=j){
                    pick = t[i-1][j-arr[i-1]];
                }
                notPick = t[i-1][j];
                t[i][j] = (pick || notPick);
            }
        }
        return t[n][sum];
    }
    public static void main(String[] args){
        int[] arr = {3,34,4,12,5,2};
        int sum = 9;
        System.out.println(isSubsetSum(arr, sum));
    }
}
