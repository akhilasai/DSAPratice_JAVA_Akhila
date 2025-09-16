package functional;

import java.util.function.BiFunction;
import java.util.function.Function;

public class BiFunctionDemo implements BiFunction<Integer,Integer,Integer> {
    public static void main(String[] args) {
        BiFunction<Integer,Integer,Integer> biFunction = new BiFunctionDemo();
        System.out.println(biFunction.apply(2,3));

        //using lambda expressions
        BiFunction<Integer,Integer,Integer> biFunctionlambda = ((integer1, integer2) -> (integer1+integer2));
        System.out.println(biFunctionlambda.apply(3,4));

        BiFunction<Integer,Integer,Integer> substractionlambda = ((integer1, integer2) -> (integer1-integer2));
        System.out.println(substractionlambda.apply(3,4));

        BiFunction<Integer,Integer,Integer> multiplicationlambda = ((integer1, integer2) -> (integer1*integer2));
        System.out.println(multiplicationlambda.apply(3,4));

        BiFunction<Integer,Integer,Integer> divisionlambda = ((integer1, integer2) -> (integer1/integer2));
        System.out.println(divisionlambda.apply(3,4));


        Function<Integer,Integer> function = (num)->num*num;

        Integer sum = biFunction.andThen(function).apply(3,4);
        System.out.println(sum);


    }

    @Override
    public Integer apply(Integer integer1, Integer integer2) {
        return integer1+integer2;
    }
}
