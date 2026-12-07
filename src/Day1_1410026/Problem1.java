package Day1_1410026;

import java.util.Arrays;
import java.util.Comparator;

public class Problem1 {


    /*
    Problem1: Given a sentence, find the word that has the highest length
     */

    public static void main(String[] args) {
        String sentence="Rushikesh Dattatray Khomane";
       String word= Arrays.stream(sentence.split(" "))
                .max(Comparator.comparing(String::length))
               .get();
        System.out.println(word);
    }




}
