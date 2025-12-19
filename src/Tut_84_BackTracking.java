public class Tut_84_BackTracking {

    static void findPermutation(String str , String ans) {
       //base case
        if (str.length() == 0){
            System.out.println(ans);
           return;
        }
        //recursion
        for (int i = 0;i<str.length();i++){
            //abcde = ab + de
            char curr = str.charAt(i);
            String newStr = str.substring(0,i) + str.substring(i+1);
            findPermutation(newStr, ans+curr);

        }
    }

    static void main(String[] args) {
     String str = "abc";
        findPermutation(str , "");
    }
}
