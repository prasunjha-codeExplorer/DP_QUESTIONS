package Dp_on_Grids;
public class Minimum_falling_path_sum {
    //Memoization -->
    public int solve(int[][] matrix,int r,int c,int[][] t){
        int n = matrix.length;
        //base case
        if(r==n-1){return matrix[r][c];}
        if(t[r][c]!=Integer.MAX_VALUE){return t[r][c];}
        int leftD = Integer.MAX_VALUE,rightD = Integer.MAX_VALUE;
        //Down
        int down = matrix[r][c] + solve(matrix,r+1,c,t);
        //Left Diagonal
        if(c>0){
            leftD = matrix[r][c] + solve(matrix,r+1,c-1,t);
        }
        //Right Diagonal
        if(c<n-1){
            rightD = matrix[r][c] + solve(matrix,r+1,c+1,t);
        }
        int min = Math.min(down,leftD);
        return t[r][c] = Math.min(min,rightD);
    }
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int minSum = Integer.MAX_VALUE;
        int[][] t = new int[n][n];
        // for(int i=0; i<n; i++){
        //     Arrays.fill(t[i],Integer.MAX_VALUE);
        // }
        // for(int i=0; i<n; i++){
        //     int ans = solve(matrix,0,i,t);
        //     minSum = Math.min(ans,minSum);
        // }
        // return minSum;

        //Tabulation --> 

        //Initialization
        for(int i=n-1; i>=0; i--){
            t[n-1][i] = matrix[n-1][i];
        }
        //code
        for(int i=n-2; i>=0; i--){
            for(int j=n-1; j>=0; j--){
                int leftD = Integer.MAX_VALUE,rightD = Integer.MAX_VALUE;
                int down = matrix[i][j] + t[i+1][j];
                if(j>0){
                    leftD = matrix[i][j] + t[i+1][j-1];
                }
                if(j<n-1){
                    rightD = matrix[i][j] + t[i+1][j+1];
                }
                int min = Math.min(down,leftD);
                t[i][j] = Math.min(min,rightD);
            }
        }
        for(int i=0; i<n; i++){
            minSum = Math.min(minSum,t[0][i]);
        }
        return minSum;
    }
}
