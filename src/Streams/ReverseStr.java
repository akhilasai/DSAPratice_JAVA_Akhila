package Streams;

import java.util.stream.Collectors;

public class ReverseStr {
    public static void main(String[] args) {
        String str = "Akhila sai";
        String revStr = str.chars()
                .peek(System.out::println)
                .mapToObj(c->(char)c)
                .collect(Collectors.collectingAndThen(Collectors.toList(),list->{
                    java.util.Collections.reverse(list);
                    return list.stream();
                }))
                .map(String::valueOf)
                .collect(Collectors.joining());
        System.out.println(revStr);
    }
}
