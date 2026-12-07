package Day5_02122026;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Problem2 {

    /*
    Problem:
           Given a String , Return a first reapeated Character
     */

    public static void main(String[] args) {
        String word="Hello World";
        char answer=word.toUpperCase()
                .chars().mapToObj(c->(char) c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                LinkedHashMap::new,
                                Collectors.counting()
                        )
                )
                .entrySet()
                .stream()
                .filter(s->s.getValue()>1)
                .map(m->m.getKey())
                .findFirst()
                .get();
        System.out.println(answer);

    }



}
