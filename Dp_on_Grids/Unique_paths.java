package Dp_on_Grids;

public class Unique_paths {
    //Memoization -->
    public int solve(int r,int c,int m,int n,int[][] t){
        //base case
        if(r>=m || c>=n){return 0;}
        if(r==m-1 && c==n-1){return 1;}
        if(t[r][c]!=-1){return t[r][c];}
        //Right
        int right = solve(r,c+1,m,n,t);
        int down = solve(r+1,c,m,n,t);

        return t[r][c] = (right+down);
    }
    public int uniquePaths(int m,int n) {
        int[][] t = new int[m+1][n+1];
        // for(int i=0; i<m; i++){
        //     Arrays.fill(t[i],-1);
        // }
        // return solve(0,0,m,n,t);

        //Tabulation --> 

        //Initialization
        for(int i=0; i<n+1; i++){
            t[m][i] = 0;
        }
        for(int i=0; i<m+1; i++){
            t[i][n] = 0;
        }
        //code
        for(int i=m-1; i>=0; i--){
            for(int j=n-1; j>=0; j--){
                int right = t[i][j+1];
                int down = t[i+1][j];
                t[i][j] = (right+down);
                if(i==m-1 && j==n-1){
                    t[i][j] = 1;
                }
            }
        }
        return t[0][0];
    }
    public static void main(String[] args){
        Unique_paths obj = new Unique_paths();
        int m = 3;
        int n = 7;
        int ans = obj.uniquePaths(m, n);
        System.out.println(ans);
    }
}
