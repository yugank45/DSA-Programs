/*ArrayList
. dynamic size
.non-primitive types of data is stored like Integer,String,Boolean
ArrayList is inbuilt data structure which is a part of java collection framework
*/

import java.util.ArrayList;
import java.util.Collections;

public class Tut_90_ArrayList {
    static void swap(ArrayList<Integer> list, int idx1,int idx2 ) {
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);

    }

    static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
//    ArrayList<String> list1 = new ArrayList<>();
//    ArrayList<Boolean> list2 = new ArrayList<>();


        //Operations in ArrayList:
    /*
    1. Add element
    2. Get element
    3. Remove element
    4. Set element
    5. Contains element
    */
        // Add Element O(1)
        list.add(5);
        list.add(6);
        list.add(4);
        list.add(1);
        list.add(2);
        list.add(9);

        list.add(1,2); // O(n)

        //Get ELement O(1)

        int element = list.get(2);
        System.out.println(element);

        //Remove ELement O(n)

        list.remove(4);
        System.out.println(list);

        // Set Element  O(n) changes the value at a given index

        list.set(2,3);

        // Contains Element O(n) Searches if element exist

        System.out.println(list.contains(9));

        // this displays size of arraylist
        System.out.println(list.size());

        for (int i = 0 ;i< list.size();i++){
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        // Reversing the arraylist

        for (int i = list.size()-1;i>=0 ;i--){
            System.out.print(list.get(i) + " ");
        }

        // Getting Maximum ELement from list

        int max = Integer.MIN_VALUE;

        for (int i = 0 ;i<list.size();i++){
//            if (max < list.get(i)){
//                max = list.get(i);
//            }
            max = Math.max(max,list.get(i));
        }


        System.out.println();
        System.out.println("Maximum Element is :" + max);

        //Swapping values in ArrayList
        int idx1= 2 ;
        int idx2 = 4;
        System.out.print(list);
        System.out.println();
        swap(list,idx1,idx2);
        System.out.print(list);

        System.out.println();
        Collections.sort(list); // ascending order sorting
        System.out.println(list);

        Collections.sort(list,Collections.reverseOrder()); //descending order sorting
        System.out.println(list);










    }


}
