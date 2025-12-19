import java.util.*;
public class Tut_91_MultiDimentionalArrayList {


    static void main(String[] args) {

//        ArrayList<ArrayList<Integer>> mainlist = new ArrayList<>();
//        ArrayList <Integer> list = new ArrayList<>();
//        list.add(2);
//        list.add(3);
//        mainlist.add(list);
//
//        ArrayList <Integer> list1 = new ArrayList<>();
//        list1.add(8);
//        list1.add(5);
//        mainlist.add(list1);
//
//        for (int i = 0;i< mainlist.size();i++){
//            ArrayList<Integer> currList = mainlist.get(i);
//            for (int j = 0 ;j< currList.size();j++){
//                System.out.print(currList.get(j) + " ");
//            }
//            System.out.println();
//        }
//        System.out.println(mainlist);

        ArrayList<ArrayList<Integer>> mainlist = new ArrayList<>();
        ArrayList <Integer> list1 = new ArrayList<>();
        ArrayList <Integer> list2 = new ArrayList<>();
        ArrayList <Integer> list3 = new ArrayList<>();

        for (int i = 1;i<=5;i++){
            list1.add(i*1);
            list2.add(i*2);
            list3.add(i*3);
        }

        mainlist.add(list1);

        mainlist.add(list2);

        mainlist.add(list3);

        System.out.println(mainlist);

        for (int i = 0;i< mainlist.size();i++){
            ArrayList<Integer> currList = mainlist.get(i);
            for (int j = 0;j< currList.size();j++){
                System.out.print(currList.get(j) + " ");
            }
            System.out.println();
        }
    }
}
