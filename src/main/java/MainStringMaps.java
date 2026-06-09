import java.util.Set;
import java.util.TreeMap;

public class MainStringMaps {
    public static void main(String[] args){
        printCharsValues("caabbcaabbc");
        printWordsReverse("hello any hello bye hello bye bye any");

    }
    public static void printWordsReverse(String s){
        ComparatorStringRevers comp = new ComparatorStringRevers();///++++Comparator
        TreeMap<String, Integer> map = new TreeMap<>(comp); //(comp) +++++/-----
        String[] ar = s.split(" ");
        for (String str: ar){
            if (map.containsKey(str) == false){
                map.put(str,1);
            }
            else {
                int value = map.get(str);
                value++;
                map.replace(str, value);
            }
        }
      // Set<String> keys = map.descendingKeySet();
        Set<String> keys = map.keySet();
        for (String key: keys){
            System.out.print(key + " = ");
            int value = map.get(key);
            System.out.println(value);
        }
    }

    public static void printCharsValues(String s){
        TreeMap<Character,Integer> map = new TreeMap<>();
        ////////fülung map
        for (int i = 0; i< s.length(); i++){
            char sym = s.charAt(i);
            if (map.containsKey(sym) == false){
                map.put(sym,1);
            }
            else {
                int value = map.get(sym);
                value++;
                map.replace(sym, value);
            }
        }
        /////////////Printing map
        Set<Character> keys = map.keySet();
        for (char key: keys){
            System.out.print(key +"->");
            int value = map.get(key);
            System.out.println(value);

        }
    }
}
/*

"hello any hello bye hello bye bye any"

                 Iterable
                    |
               Collection
        |                        |
       List                     Set
|              |           |          |
ArrayList    LinkedList  HashSet     TreeSet
                           |
                      LinkedHashSet


                              Map
                         |            |
                    HashMap         TreeMap
                      |
                   LinkedHashMap


           keys==================================
set ["kiwi", "apple", "grape", "orange", "banana"]    <-map
       |         |       |         |          |
      50        70      20        80         70
      values=====================================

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