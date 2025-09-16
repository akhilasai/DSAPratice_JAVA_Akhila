import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class maxmin {
    public static void main(String[] args) {
        List<Integer> numbs = Arrays.asList(2, 8, 3, 10);

        int max = numbs.stream().max(Integer::compare).get();
        int min = numbs.stream().min(Integer::compare).get();
        System.out.println(max + " "+ min);

        List<String> names = Arrays.asList("A", "B", "C");

        List<String> result = names.stream()
                .collect(Collectors.toList());

        System.out.println(names);
        System.out.println(result);

    }
}
