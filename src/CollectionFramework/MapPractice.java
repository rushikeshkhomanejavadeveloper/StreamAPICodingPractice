package CollectionFramework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class MapPractice {
    public static void main(String[] args)
    {
       /* String s1="FB";
        String s2="Ea";
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        System.out.println(s1.equals(s2));
*/
        Map<Integer,String> map=new HashMap<>();

        map.put(1,"Rushikesh");
        map.put(2,"Pushkar");
        map.put(4,"Sanket");
        map.put(3,"Tushar");


        map.put(null,"Pranav");

        System.out.println(map);

        Map<Integer,String> map1=new LinkedHashMap<>();

        map1.put(1,"Rushikesh");
        map1.put(2,"Pushkar");
        map1.put(4,"Sanket");

        map1.put(3,"Tushar");
        map1.put(null,"Pranav");

        System.out.println(map1);




        Iterator<Map.Entry<Integer, String>> iterator = map.entrySet().iterator();

        for (; iterator.hasNext();) {
            Map.Entry<Integer, String> entry = iterator.next();
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        Iterator<Map.Entry<Integer,String>> entryIterator=map1.entrySet().iterator();
        while(entryIterator.hasNext()){
            Map.Entry<Integer,String> entry=entryIterator.next();
            System.out.println(entry.getKey()+"=="+entry.getValue());
        }


    }


}
