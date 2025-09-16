import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class convertListtoMap {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana");

        Map<String, Integer> map = list.stream()
                .collect(Collectors.toMap(
                        str -> str,
                        str -> str.length()
                ));

        System.out.println(map);
    }
}
