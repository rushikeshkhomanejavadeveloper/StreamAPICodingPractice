package Day1_1410026;

import java.util.Arrays;

public class Problem2 {

    /*
    Problem2: Remplove duplicate character from the string
     */

    public static void main(String[] args) {
        String word="Rushikesh";
       // word.chars().distinct().mapToObj(x->(char)x)
       //         .forEach(System.out::println);

       Arrays.stream(word.split("")).distinct()
                .forEach(System.out::println);
    }
}
