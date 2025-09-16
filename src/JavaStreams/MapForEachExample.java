package JavaStreams;

import java.util.HashMap;
import java.util.Map;

public class MapForEachExample {
    public static void main(String[] args) {
        Map<Integer,Personn> personnMap = new HashMap<>();
        personnMap.put(1,new Personn("Akki",26));
        personnMap.put(2,new Personn("Saro",25));

        //forEach
        for(Map.Entry<Integer,Personn> entry:personnMap.entrySet()){
            System.out.println(entry.getKey() + " : "+entry.getValue().getName());
        }

        //streams
        personnMap.entrySet().stream().forEach((k)->{
            System.out.println(k.getKey()+ ":"+k.getValue().getName());
        });
    }
}
