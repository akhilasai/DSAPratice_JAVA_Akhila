package JavaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindElementsExample {
    public static void main(String[] args) {
        List<Integer> integers = Arrays.asList(1,2,3,4,1);
        // FindFirst  and FindAny()
        Optional<Integer> first = integers.stream().findFirst();
        System.out.println(first);
        first.ifPresent((s)->System.out.println(s));

        Optional<Integer> any = integers.stream().findAny();
        System.out.println(any);
        any.ifPresent((s)->System.out.println(s));

    }
}
