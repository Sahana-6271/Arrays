package LInearSearchProblems;

public class LinearSearch {
    public static void main(String[] args) {
        int nums[] = {3,1,5,7,4,6,88};
        int target = 6;
        int ans = linearSearch3(nums,target);//if function return boolean change type to boolean
        System.out.println(ans);
    }

    static boolean linearSearch1(int[] arr, int target){// return type imp
        if(arr.length==0){//true or false boolean
            return false;
        }
        for(int ele : arr){
            if(ele==target){
                return true;
            }
        }
        return false;
    }

    static int  linearSearch2(int[] arr, int target){
        if(arr.length==0){
            return -1;
        }
        for(int ele : arr){
            if(ele==target){
                return ele;
            }
        }
        return Integer.MAX_VALUE;
    }

    static int  linearSearch3(int[] arr, int target){
        if(arr.length==0){
            return -1;
        }
        for(int index=0 ; index<arr.length ; index++){
            int ele = arr[index];
            if(ele==target){
                return index;
            }
        }
        return -1;
    }
}
