package Day2_15102026;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Problem2
{

    //Given a list of programming language,convert every string to uppercase using stream api
    public static void main(String[] args){

        System.out.println(uppercaseProgrammingLanguageList(Arrays.asList("Java","PyThon","javascript","ReactJs","GoLang","CPP","C")));

    }
    public static List<String> uppercaseProgrammingLanguageList(List<String> programmingLanguageList){
        return programmingLanguageList.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
    }

}
