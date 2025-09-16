package JavaStreams;

import java.util.*;
import java.util.stream.Stream;

public class CreateStreamObject {
    public static void main(String[] args) {
        //create a Stream
        Stream<String> streamValues = Stream.of("a","b","c");
        streamValues.forEach(System.out::println);

        //create a stream from sources
        //1.Collection
        Collection<String> collection = Arrays.asList("java","angular");
        Stream<String> streamCollection = collection.stream();
        streamCollection.forEach(System.out::println);

        List<String> list = Arrays.asList("java","angular");
        Stream<String> streamList = list.stream();
        streamList.forEach(System.out::println);

        Set<String> set = new HashSet<>(list);
        Stream<String> streamSet = set.stream();
        streamSet.forEach(System.out::println);

        //2.Arrays

        String[] array={"a","b"};
        Stream<String> streamArray = Arrays.stream(array);
        streamArray.forEach(System.out::println);


    }
}
