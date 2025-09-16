package Streams;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyofCharacters {
    public static void main(String[] args) {
        String str = "Akhila sai";
        Map<Character,Long> map = str.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(map);
    }
}
