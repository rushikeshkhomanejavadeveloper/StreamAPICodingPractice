package CollectionFramework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListArrayListProblems {

    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(1,3);
        list.add(2);
        list.add(3);
        list.add(8);
        list.add(5);
        list.add(7);

       list.forEach(System.out::print);
        System.out.println("\n Remove Element");
        list.remove(0);
        list.forEach(System.out::print);

        Collections.sort(list);
        System.out.println("\n=================");
        list.forEach(System.out::println);




    }

}
