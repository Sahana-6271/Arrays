package LInearSearchProblems;

public class LinearSearchRange {
    public static void main(String[] args) {
        int nums[] = {3,1,5,7,4,6,88};
        int target = 5;
        int ans = linearSearch3(nums,target,1,4);//if function return boolean change type to boolean
        System.out.println(ans);
    }

    static int  linearSearch3(int[] arr, int target,int start , int end){
        if(arr.length==0){
            return -1;
        }
        for(int index=start ; index<end ; index++){
            int ele = arr[index];
            if(ele==target){
                return index;
            }
        }
        return -1;
    }
}
