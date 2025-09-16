package MethodReference;

import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;

@FunctionalInterface
interface Printable{
    void print(String msg);
}
public class MethodReferenceDemo {
    public void display(String msg){
        msg = msg.toUpperCase();
        System.out.println(msg);
    }

    public static int add(int a,int b){
        return a+b;
    }
    public static void main(String[] args) {
        //Method Reference to a static method (lambda expression)
        Function<Integer,Double> function = (num)->Math.sqrt(num);
        System.out.println(function.apply(4));

        //method reference
        Function<Integer,Double> functionMethod = Math::sqrt;
        System.out.println(functionMethod.apply(4));

        //lambda expression
        BiFunction<Integer,Integer,Integer> biFunction = (x,y)->MethodReferenceDemo.add(x,y);
        System.out.println(biFunction.apply(4,5));

        //Method Reference
        BiFunction<Integer,Integer,Integer> biFunctionMethod = MethodReferenceDemo::add;
        System.out.println(biFunctionMethod.apply(4,5));

        //Method Reference to an instance Method of an object
        MethodReferenceDemo methodReferenceDemo = new MethodReferenceDemo();

        //lambda expression
        Printable printable = (msg)->methodReferenceDemo.display(msg);
        printable.print("Hey Hi");

        //Method Reference
        Printable printableMethod = methodReferenceDemo::display;
        printableMethod.print("Hello");

        //Reference to the instance Method of arbitrary object
        //Sometimes, we call a method of argument in the lambda expression
        //In that case, we can use a method reference to call an instance
        //method of arbitrary object of a specific type.

        Function<String,String> function1 = (input)->input.toLowerCase();
        System.out.println(function1.apply("Java"));

        //Method Reference
        Function<String,String> functionMethod1 = String::toLowerCase;
        System.out.println(functionMethod1.apply("Java"));

        String[] array = {"A","E","I","O","U","a","e","i","o","u"};

        //using lambda
        Arrays.sort(array,(a,b)->a.compareToIgnoreCase(b));

        //using Method Reference
        Arrays.sort(array,String::compareToIgnoreCase);

        //4. Reference to a constructor
        List<String> list = new ArrayList<>();
        list.add("Banana");
        list.add("Apple");
        list.add("Banana");
        list.add("Water Melon");

        //using lambda
        Function<List<String>, Set<String>> setFunction = (fruitList)->new HashSet<>(fruitList);
        System.out.println(setFunction.apply(list));

        //using Method Reference
        Function<List<String>, Set<String>> setFunctionMethod =HashSet::new;
        System.out.println(setFunctionMethod.apply(list));

    }
}
