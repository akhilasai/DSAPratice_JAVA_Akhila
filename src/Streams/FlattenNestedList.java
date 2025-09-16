package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlattenNestedList {
    public static void main(String[] args) {
        List<List<Integer>> nested = Arrays.asList(Arrays.asList(1,2), Arrays.asList(3,4));
        System.out.println(nested);
        List<Integer> flat = nested.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println(flat);

    }
}
