package functional;

import java.util.function.BiPredicate;

public class BiPredicateDemo implements BiPredicate<String,String> {
    public static void main(String[] args) {
        BiPredicate<String,String> biPredicate = new BiPredicateDemo();
        System.out.println(biPredicate.test("Akhi","Akhi"));

        //using lambda expression
        BiPredicate<String,String> biPredicatelambda = (s1,s2)->s1.equals(s2);
        System.out.println(biPredicatelambda.test("Akhi","Akhila"));

        BiPredicate<Integer,Integer> biPredicate1 = (x,y)->x>y;

        BiPredicate<Integer,Integer> biPredicate2 = (x,y)->x==y;

        boolean res1 = biPredicate1.and(biPredicate2).test(20,10);
        boolean res2 = biPredicate1.or(biPredicate2).test(20,10);

        System.out.println(res1);
        System.out.println(res2);


    }

    @Override
    public boolean test(String s1, String s2) {
        return s1.equals(s2);
    }
}
