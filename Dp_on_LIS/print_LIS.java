package Dp_on_LIS;
import java.util.*;
public class print_LIS {
    // User function Template for Java
    public ArrayList<Integer> printLIS(int[] arr,int[] t,int ind,int maxVal){
        int n = arr.length;
        ArrayList<Integer> list = new ArrayList<>();
        list.add(arr[ind]);
        maxVal-=1;
        for(int i=ind+1; i<n; i++){
            if(t[i]==maxVal){
                list.add(arr[i]);
                maxVal-=1;
                if(maxVal==0){break;}
            }
        }
        return list;
    }
    public ArrayList<Integer> getLIS(int arr[]) {
        // Code here
        int n = arr.length;
        int[] t = new int[n];
        // Initialzation
        t[n-1] = 1;
        int maxVal=0;
        int ind=0;
        for(int i=n-2; i>=0; i--){
            int max = 1;
            for(int j=i+1; j<n; j++){
                if(arr[j] > arr[i]){
                    int val = 1 + t[j];
                    max = Math.max(max,val);
                }
            }
            t[i] = max;
            if(maxVal <= max){
                maxVal = max;
                ind = i;
            }
        }
        return printLIS(arr,t,ind,maxVal);
    }
}

