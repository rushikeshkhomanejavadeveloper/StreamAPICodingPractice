package Day3_25112026;

import java.util.*;
import java.util.stream.Collectors;

public class Problem2 {


    public static void main(String[] args) {
        /*
        Problem:Given a list of string,Return a map of String and its length
  {"BANANA":6}
  {6:{BANANA,APPLE}}


         */

        List<String> listOfString= Arrays.asList("BANANA","BANANA","MANGO","KIWI","APPLE","ORANGE");
        Map<String,Integer> mapOfStringWithItsLength=listOfString.stream().collect(
                Collectors.toMap(
                        fruits->fruits,  //getting the string
                        String::length   //getting the length of string
                        , (existing,duplicate)->existing
                )

        );
        System.out.println(mapOfStringWithItsLength);



    }


}
