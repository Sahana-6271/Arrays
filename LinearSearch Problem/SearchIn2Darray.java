package LInearSearchProblems;

import java.util.Arrays;

public class SearchIn2Darray {
    public static void main() {
       int[][] a = {{1, 4, 7, 3},
               {6, 8},
               {56,80,3}};

       int t=80;
       int[] ans = search(a,t);
       int max = maxx(a);
        System.out.println("found at"+ Arrays.toString(ans));
        System.out.println("max value "+max);
    }
    static int[] search(int[][] a , int t){
       for(int row = 0 ; row<a.length ; row++){
           for(int col = 0 ; col<a[row].length ; col++){
               if(a[row][col]==t){
                   return new int[]{row,col};
               }
           }
       }
       return new int[]{-1,-1};
    }
    static int maxx(int[][] a){
        int max_val = Integer.MIN_VALUE;
        for(int[] aa : a){
            for(int ele :aa){
                if(ele>max_val){
                    max_val=ele;
                }
            }
        }
        return max_val;
    }
}
