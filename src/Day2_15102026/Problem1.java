package Day2_15102026;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Problem1 {

    //Given a list of integer and find out even numbers from that list using stream api

    public static void main(String[] args) {
        System.out.println(findAllEvenNumbers(Arrays.asList(1,2,3,4,5,6,7,8,9,10)));
    }
    public static List<Integer> findAllEvenNumbers(List<Integer> list){
        return list.stream()
                .filter(number->number%2==0)
                .collect(Collectors.toList());

    }

}
