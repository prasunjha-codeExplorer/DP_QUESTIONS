package Dp_on_Grids;

public class Ninja_training {
    // User function Template for Java
    //Memoization -->
    public static int solve(int[][] arr,int ind,int prevDay,int[][] t){
        //base case
        if(ind==arr.length-1){return arr[ind][prevDay];}
        if(t[ind][prevDay]!=-1){return t[ind][prevDay];}
        int max = 0;
        for(int i=0; i<3; i++){
            if(i!=prevDay){
                int ans = arr[ind][prevDay] + solve(arr,ind+1,i,t);
                max = Math.max(max,ans);
            }
        }
        return t[ind][prevDay] = max;
    }
    public static int maximumPoints(int arr[][]) {
        // code here
        int n = arr.length;
        int[][] t = new int[n][3];
        // for(int i=0; i<arr.length; i++){
        //     Arrays.fill(t[i],-1);
        // }
        // int max1 = solve(arr,0,0,t);
        // int max2 = solve(arr,0,1,t);
        // int max3 = solve(arr,0,2,t);
        // max2 = Math.max(max2,max1);
        // return Math.max(max2,max3);
        
        //Tabulation -->
        
        //Initialization
        t[n-1][0] = arr[n-1][0];
        t[n-1][1] = arr[n-1][1];
        t[n-1][2] = arr[n-1][2];
        int maxMeritPoint = 0;
        //code
        for(int i=n-2; i>=0; i--){
            for(int j=0; j<3; j++){ // iteration on the columns for each ith row
                int max = 0;
                for(int k=0; k<3; k++){
                    if(k!=j){
                        int ans = arr[i][j] + t[i+1][k];
                        max = Math.max(max,ans);
                    }
                }
                t[i][j] = max;
                maxMeritPoint = Math.max(maxMeritPoint,max);
            }
        }
        return maxMeritPoint;
    }
    public static void main(String[] args){
        Ninja_training obj = new Ninja_training();
        int[][] arr = {{1,2,5},{3,1,1},{4,5,3}};
        int ans  = obj.maximumPoints(arr);
        System.out.println(ans);
    }
}
