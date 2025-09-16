import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseString {
    public static void main(String[] args) {
        String str = "Akhila";
        char[] chars = str.toCharArray();
        String rev = "";
        for(int i=chars.length-1 ; i>=0 ; i--){
            rev = rev + chars[i];
        }
        System.out.println("rev : "+rev);
        System.out.println("chars : "+ Arrays.toString(chars));
        List<Character> charArray = str.chars().
                peek(c -> System.out.println((char)c))
                .mapToObj(s->(char)s)
        .collect(Collectors.toList());
//        System.out.println(charArray);
    }
}
