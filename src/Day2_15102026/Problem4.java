package Day2_15102026;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Problem4 {

    //Sort the given list of integers from largest to smallest using the Stream API.

    public static void main(String[] args){
        System.out.println(listOfNumbersInDescendingOrder(Arrays.asList(1,2,4,5,9,4,3,6,7)));
    }
    public static List<Integer> listOfNumbersInDescendingOrder(List<Integer> list){
        return list.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
    }
}
