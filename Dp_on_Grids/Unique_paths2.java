package Dp_on_Grids;
public class Unique_paths2 {
    //Memoization -->
    public int solve(int[][] obstacleGrid,int r,int c,int[][] t){
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        //base case
        if(r>=m || c>=n){return 0;}
        if(obstacleGrid[r][c]==1){return 0;}
        if(r==m-1 && c==n-1){return 1;}
        if(t[r][c]!=-1){return t[r][c];}

        int right = solve(obstacleGrid,r,c+1,t);
        int down = solve(obstacleGrid,r+1,c,t);

        return t[r][c] = (right+down);
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int[][] t = new int[m+1][n+1];
        // for(int i=0; i<m; i++){
        //     Arrays.fill(t[i],-1);
        // }
        // return solve(obstacleGrid,0,0,t);

        //Tabulation -->

        //Initialization
        for(int i=0; i<n+1; i++){
            t[m][0] = 0;
        }
        for(int i=0; i<m+1; i++){
            t[0][n] = 0;
        }
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(obstacleGrid[i][j]==1){t[i][j] = 0;}
            }
        }
        //code
        for(int i=m-1; i>=0; i--){
            for(int j=n-1; j>=0; j--){
                if(obstacleGrid[i][j]!=1){
                    int right = t[i][j+1];
                    int down = t[i+1][j];
                    t[i][j] = (right+down);
                    if(i==m-1 && j==n-1){t[i][j] = 1;}
                }
            }
        }
        return t[0][0];
    }
    
}

