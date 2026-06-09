import java.util.*;

public class HWMainMapsCollection {
    public static void main(String[] args){

        TreeMap<String,Integer> tmap = new TreeMap<>();
        tmap.put("Berlin",3900000);
        tmap.put("Hamburg",1800000);
        tmap.put("Aalen",68000);
        tmap.put("Schwaebisch Hall",43000);
        tmap.put("Nuerenberg",544000);
        System.out.println(tmap);

        HashMap<String,Integer> hmap = new HashMap<>();
        hmap.put("Berlin",3900000);
        hmap.put("Hamburg",1800000);
        hmap.put("Aalen",68000);
        hmap.put("Schwaebisch Hall",43000);
        hmap.put("Nuerenberg",544000);
        System.out.println(hmap);

        LinkedHashMap<String,Integer> lmap = new LinkedHashMap<>();
        lmap.put("Berlin",3900000);
        lmap.put("Hamburg",1800000);
        lmap.put("Aalen",68000);
        lmap.put("Schwaebisch Hall",43000);
        lmap.put("Nuerenberg",544000);
        System.out.println(lmap);

        printCitiesMap(hmap);
        printCitiesMap(lmap);
        printCitiesMap(tmap);

    }

    private static void printCitiesMap(Map<String, Integer> map) {
        Set<String> set = map.keySet();
        for (String key: set){
            System.out.print(key + " => ");
            map.get(key);
            int value = map.get(key);
            System.out.println(value);
        }
        System.out.println("**************");
    }
}





/*
HOMEWORK
1. Create class MainMapsCollection
   HashMap, LinkedHashMap, TreeMap

   ["Berlin", "Tel-Aviv", "" ......... ]
        |           |
    3000000     5000000
    printCitiesMap(Map<> map)

    Berlin => 3000000
    .............

 */