package Day5_02122026;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Problem1 {

    /*
    problem: Given a String ,Find the first non repeated character
     */

    public static void main(String[] args) {

        String word="Hello World";
/*  //first solution
       String answer= Arrays.stream(word.split(""))
                .filter(s->word.indexOf(s)==word.lastIndexOf(s))
                .findFirst().get();
        System.out.println(answer);
*/

        char answer=word.toUpperCase().chars().mapToObj(c->(char) c)
                .collect(Collectors.groupingBy(Function.identity()
                , LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(m->m.getValue()==1)
                .map(m->m.getKey()).findFirst().get();
        System.out.println(answer);


    }



}
