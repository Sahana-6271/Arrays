package LInearSearchProblems;
import java.util.Arrays;

public class SearchInString {
    public static void main(String[] args) {
        String name= "sahana";
        char ch = 'q';
        boolean ans = search1(name , ch);//if function return boolean change type to boolean
        System.out.println(ans);
        System.out.println(Arrays.toString(name.toCharArray()));
        System.out.println(name.toCharArray());
    }

    static boolean  search(String name , char ch){
        if(name.length()==0){
            return false;
        }
        for(char ele : name.toCharArray()){
            if(ele==ch){
                return true;
            }
        }
        return false;
    }
    static boolean  search1(String name , char ch){
        if(name.length()==0){
            return false;
        }
        for(int i=0 ; i< name.length() ;i++){
            if(name.charAt(i)==ch){
                return true;
            }
        }
        return false;
    }
}
