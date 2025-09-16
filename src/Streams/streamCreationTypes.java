package Streams;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class streamCreationTypes {
    public static void main(String[] args) {
        //    1.From Collections:
//    Collection.stream() - Most collections like List,set,Queue provide a stream() method
//    to create a sequential stream from their elements

        List<String> list = Arrays.asList("Akki","Hema","Ramya");
        System.out.println("list:"+list);
        Stream<String> streamsList = list.stream();
        streamsList.forEach(System.out::println);
//      Collection.parallelStream() - For Parallel Processing
        List<Integer> integers = Arrays.asList(1,2,6,7,8);
        Stream<Integer> parallelIntegers = integers.parallelStream();
       parallelIntegers.forEach(System.out::println);

//      2.From Arrays - Arrays.stream(T[] Array) - method creates stream of array of objects

        String[] cities = {"Hyd","Sec"};
        Stream<String> cityNames = Arrays.stream(cities);
        cityNames.forEach(System.out::println);

//       3.empty stream
        Stream<String> emptyStream = Stream.empty();
        emptyStream.forEach(System.out::println);

//        4.Stream.of()
        Stream<Integer> integers1 = Stream.of(1,2,3,4,6);
        integers1.forEach(System.out::println);

//        5.Stream.builder().add(T element) - It provides builder pattern
//        for constructing a stream by adding elements sequentially
        Stream<String> buildStream = Stream.<String>builder()
                .add("Hi")
                .add("Hello")
                .build();
        buildStream.forEach(System.out::println);

//        6.Stream.generate(Supplier<T> supplier) - Generate Infinite Streams
        Stream<Double> randomNumbers = Stream.generate(Math::random).limit(6);
        randomNumbers.forEach(System.out::println);
        //Iterating the Streams
        Stream<Integer> evenNumbers = Stream.iterate(0,n->n+2).limit(10);
        evenNumbers.forEach(System.out::println);



    }

}
