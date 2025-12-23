

class Solution {
    //Memoization -->
    public int fibonacci(int n,int[] t){
        //base case
        if(n==0 || n==1){return 1;}
        if(t[n]!=0){return t[n];}
        return t[n] = fibonacci(n-1,t) + fibonacci(n-2,t); // Recurrence Relation
    }
    public int climbStairs(int n) {
        int[] t = new int[n+1];
        // return fibonacci(n,t);    
        
        //Tabulation --> 
        //Initialization 
        t[0] = t[1] = 1;
        //code
        for(int i=2; i<n+1; i++){
            t[i] = t[i-1] + t[i-2]; // Recurrence Relation
        }
        return t[n];
    }
}
