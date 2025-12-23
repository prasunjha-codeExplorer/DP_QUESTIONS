package Dp_on_Grids;

import java.util.List;

public class Minimum_path_sum_in_a_triangle {
    //Memoization -->
    public int solve(List<List<Integer>> triangle,int i,int j,int[][] t){
        int n = triangle.size();
        //base case
        if(i==n-1){
            return triangle.get(i).get(j);
        }
        if(t[i][j]!=Integer.MAX_VALUE){return t[i][j];}
        List<Integer> list = triangle.get(i);
        int oneStep = list.get(j) + solve(triangle,i+1,j,t);
        int twoStep = list.get(j) + solve(triangle,i+1,j+1,t);

        return t[i][j] = Math.min(oneStep,twoStep);
        }
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[][] t = new int[n][n];
        // for(int i=0; i<n; i++){
        //     Arrays.fill(t[i],Integer.MAX_VALUE);
        // }
        // return solve(triangle,0,0,t);

        //Tabulation -->

        //Initialization
        List<Integer> l = triangle.get(n-1);
        for(int i=0; i<l.size(); i++){
            t[n-1][i] = l.get(i);
        }
        //code
        for(int i=n-2; i>=0; i--){
            List<Integer> list = triangle.get(i);
            for(int j=0; j<=i; j++){
                int oneStep = list.get(j) + t[i+1][j];
                int twoStep = list.get(j) + t[i+1][j+1];
                t[i][j] = Math.min(oneStep,twoStep);
            }
        }
        return t[0][0];
    }
}
