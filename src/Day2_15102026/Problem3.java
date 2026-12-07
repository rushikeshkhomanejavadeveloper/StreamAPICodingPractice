package Day2_15102026;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Problem3 {
    //Remove duplicate numbers from a list while preserving their original encounter order.
    public static void main(String[] args){
        System.out.println(uniqueNumberList(Arrays.asList(1,2,3,2,3,4,5,6,7,5,4,3,56,6,1)));
    }
    public static List<Integer> uniqueNumberList(List<Integer> listOfNumbers){
        return listOfNumbers.stream()
                .distinct()
                .collect(Collectors.toList());
    }
}
