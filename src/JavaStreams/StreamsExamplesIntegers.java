package JavaStreams;

import java.util.Comparator;
import java.util.stream.Stream;

public class StreamsExamplesIntegers {
    public static void main(String[] args) {
        //count,max and min
        Stream<Integer> stream = Stream.of(1,2,4,5,6,7);
        System.out.println(stream.count());
        Integer min = Stream.of(1,2,4,5,6,7).min(Comparator.comparingInt(Integer::valueOf)).get();
        System.out.println("min:"+min);
        Integer max = Stream.of(1,2,4,5,6,7).max(Comparator.comparing(Integer::valueOf)).get();
        System.out.println("max:"+max);
    }
}
