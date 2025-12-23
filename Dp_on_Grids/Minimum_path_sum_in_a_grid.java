package Dp_on_Grids;

public class Minimum_path_sum_in_a_grid {
    //Memoization -->
    public int solve(int[][] grid,int r,int c,int[][] t){
        int m = grid.length;
        int n = grid[0].length;
        //base case
        if(r==m-1 && c==n-1){return grid[r][c];}
        if(t[r][c]!=-1){return t[r][c];}
        int right=Integer.MAX_VALUE,down=Integer.MAX_VALUE;
        //Right
        if(c<n-1){
            right = grid[r][c] + solve(grid,r,c+1,t);
        }
        //Down
        if(r<m-1){
            down = grid[r][c] + solve(grid,r+1,c,t);
        }
        return t[r][c] = Math.min(right,down);
    }
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] t = new int[m][n];
        // for(int i=0; i<m; i++){
        //     Arrays.fill(t[i],-1);
        // }
        // return solve(grid,0,0,t);

        //Tabulation -->

        //Initialization
        t[m-1][n-1]  = grid[m-1][n-1];
        for(int i=m-2; i>=0; i--){
            t[i][n-1] = grid[i][n-1] + t[i+1][n-1]; // As only one way is possible to go to the (m-1,n-1)th cell from the last col as going down only!
        }
        for(int i=n-2; i>=0; i--){
            t[m-1][i] = grid[m-1][i] + t[m-1][i+1]; //As only one way is possible to go to the (m-1,n-1)th cell from the last row as goind right only!
        }
        //code
        for(int i=m-2; i>=0; i--){
            for(int j=n-2; j>=0; j--){
                int right = grid[i][j] + t[i][j+1];
                int down = grid[i][j] + t[i+1][j];
                t[i][j] = Math.min(right,down);
            }
        }
        return t[0][0];
    }
    
}

