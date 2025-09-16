package Streams;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountVowelsConsonantsSpecialCharacters {
    public static void main(String[] args) {
        String str="Hello@Akhila";
        Map<String,Long> map = str.chars()
                .mapToObj(c->(char)c)
                .collect(
                        Collectors.groupingBy(
                                c->Character.isLetter(c) ?
                                        ("aeiouAEIOU").indexOf(c)>=0 ? "Vowel":"Consonant"
                                        :"Special Charcter",Collectors.counting()));
        System.out.println(map);

    }
}
