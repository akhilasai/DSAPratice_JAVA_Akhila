package functional;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class BiConsumerDemo implements BiConsumer<Integer,Integer> {
    public static void main(String[] args) {
        BiConsumer<Integer,Integer> biConsumer = new BiConsumerDemo();
        biConsumer.accept(3,6);

        //using lambda expressions
        BiConsumer<Integer,Integer> biConsumerlambda = ((integer1, integer2) -> System.out.println(integer1+integer2));
        biConsumerlambda.accept(3,6);

        BiConsumer<Integer,Integer> sublambda = ((integer1, integer2) -> System.out.println(integer1-integer2));
        sublambda.accept(3,6);

        BiConsumer<Integer,Integer> mullambda = ((integer1, integer2) -> System.out.println(integer1*integer2));
        mullambda.accept(3,6);

        BiConsumer<Integer,Integer> divlambda = ((integer1, integer2) -> System.out.println(integer1/integer2));
        divlambda.accept(3,6);

        Map<Integer,String> maps = new HashMap<>();
        maps.put(1,"Java");
        maps.put(2,"Angular");

        maps.forEach((k,v)->{
            System.out.println(k);
            System.out.println(v);
        });

    }

    @Override
    public void accept(Integer integer1, Integer integer2) {
        System.out.println(integer1+integer2);
    }
}
