package functional;

import java.util.function.Function;

class FunctionImpl implements Function<String,Integer>{

    @Override
    public Integer apply(String s) {
        return s.length();
    }
}
public class FunctionDemo {
    public static void main(String[] args) {
//        Function<String,Integer> function = new FunctionImpl();
//        function.apply("Akhila");
//        System.out.println(function.apply("Akhila"));

//        Function<String,Integer> function = (String s)->{
//           return s.length();
//        };

        Function<String,Integer> function = (String s)->s.length();
        System.out.println(function.apply("Akhila"));
    }
}
