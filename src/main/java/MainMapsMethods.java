import java.util.*;

public class MainMapsMethods {
    public static void main(String[] args){
        LinkedHashMap<String,Integer> lmap = new LinkedHashMap<>();
        lmap.put("kiwi",50);
        lmap.put("apple",70);
        lmap.put("grape",20);
        lmap.put("orange",80);
        lmap.put("banana",70);
        lmap.put("banana",20);
        System.out.println(lmap);
        int value = lmap.get("grape");
        System.out.println(value);
        lmap.put("banana",20);
        System.out.println(lmap);
        boolean res = lmap.containsKey("apple");
        System.out.println(res);
        Set<String> keys = lmap.keySet();
        System.out.println(keys);
        lmap.remove("orange");  // udaljaetsja klü4om
        System.out.println(lmap);
        lmap.remove("grape",35);   //esli cowpadaet, to udaljaet
        System.out.println(lmap);
        lmap.replace("grape", 45);
        System.out.println(lmap);
        lmap.replace("grape",45,67);
        System.out.println(lmap);
    }
}
