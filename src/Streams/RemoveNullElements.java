package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class RemoveNullElements {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("A", null, "B");
        List<String> cleaned = list.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        System.out.println(cleaned);

    }
}
