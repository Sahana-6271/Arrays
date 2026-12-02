package LInearSearchProblems;

public class MinMax {
    static void main() {
        int a[] = {57,3,55,33,98,0,89,-1};
        int min=Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int i=0 ; i<a.length;i++){
            if(a[i]<min){
                min=a[i];
            }
        }
        for(int i=0 ; i<a.length;i++){
            if(a[i]>max){
                max=a[i];
            }
        }
        System.out.println(min);
        System.out.println(max);
    }
}
