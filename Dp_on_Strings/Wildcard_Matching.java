package Dp_on_Strings;

public class Wildcard_Matching {
    public boolean check(String p,int ind){
        for(int i=0; i<=ind; i++){
            if(p.charAt(i)!='*'){return false;}
        }
        return true;
    }
    
    //Memoization -->
    public boolean solve(String s,String p,int ind1,int ind2,int[][] t){
        //Base case
        if(ind1>=0 && ind2<0){return false;}
        if(ind1<0){
            return check(p,ind2);
        }
        if(t[ind1][ind2]!=-1){
            if(t[ind1][ind2]==1){return true;}
            return false;
        }
        boolean flag = false;
        if(s.charAt(ind1)==p.charAt(ind2) || p.charAt(ind2)=='?'){
            flag = solve(s,p,ind1-1,ind2-1,t);
        }
        if(p.charAt(ind2)=='*'){
        String str = s.substring(0,ind1+1);
        for(int i=0; i<=str.length(); i++){
            flag = flag || solve(s,p,ind1-i,ind2-1,t);
        }
        }

        if(flag){t[ind1][ind2] = 1;}
        else{t[ind1][ind2] = 0;}

        return flag;
    }
    public boolean isMatch(String s, String p) {
        int n = s.length();
        int m = p.length();
        boolean[][] t = new boolean[n+1][m+1];
        // int[][] t = new int[n][m];
        // for(int i=0; i<n; i++){
        //     Arrays.fill(t[i],-1);
        // }
        // return solve(s,p,n-1,m-1,t);

        //Tabulation -->
        //Initialization -->
        for(int i=1; i<n+1; i++){
            t[i][0] = false;
        }
        for(int i=1; i<m+1; i++){
            boolean flag = true;
            for(int j=0; j<i; j++){
                if(p.charAt(j)!='*'){flag=false; break;}
            }
            t[0][i] = flag;
        }
        t[0][0] = true;
        //code
        for(int i=1; i<n+1; i++){
            for(int j=1; j<m+1; j++){
                boolean flag = false;
                if(s.charAt(i-1)==p.charAt(j-1) || p.charAt(j-1)=='?'){
                    flag = t[i-1][j-1];
                }
                else if(p.charAt(j-1)=='*'){
                    String str = s.substring(0,i);
                    for(int idx=0; idx<=str.length(); idx++){
                        flag = flag || t[i-idx][j-1];
                    }
                }
                t[i][j] = flag;
            }
        }
        return t[n][m];
    }
    public static void main(String[] args){
        Wildcard_Matching wm = new Wildcard_Matching();
        String s = "adceb";
        String p = "a*c?b";
        System.out.println(wm.isMatch(s,p));
    }
}
