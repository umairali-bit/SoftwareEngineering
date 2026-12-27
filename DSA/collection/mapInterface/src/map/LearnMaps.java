package map;

import java.util.*;

public class LearnMaps {
    public static void main(String[] args) {


//        List <Integer> list = new ArrayList<>();

        Map <String, String> map = new HashMap<>();

        map.put("us", "United States");
        map.put("my", "Malaysia");
        map.put("pk", "Pakistan");

        System.out.println(map);

//       removing an element
        map.remove("us");
        System.out.println(map);

//        checking presence of an element
        System.out.println(map.containsKey("pk"));

//        checking if an element is present, if not adding that element to our map
        map.putIfAbsent("in", "India");
        System.out.println(map);

//        to retrieve an element
        System.out.println(map.get("pk"));

//        getting the value or using the default value
        System.out.println(map.getOrDefault("en", "United States"));


//        keyset
        Set<String> keys = map.keySet();
        System.out.println(keys);

        ArrayList<String> keyList = new ArrayList<>(keys);
        System.out.println(keyList);


//        values()
        System.out.println(map.values());
        ArrayList<String> valueList = new ArrayList<>(map.values());
        System.out.println(valueList);


//        entrySet
        Set<Map.Entry<String, String>> entries = map.entrySet();
        for (Map.Entry<String, String> entry : entries) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }



    }

}
