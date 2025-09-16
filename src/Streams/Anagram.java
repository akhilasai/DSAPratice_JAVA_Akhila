package Streams;

import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {
        String s1 = "listen", s2 = "silent";
        boolean isAnagram = s1.chars().sorted().toArray().equals(s2.chars().sorted().toArray()); // But better use Arrays.equals

        System.out.println(Arrays.toString(s1.chars().sorted().toArray()));
        System.out.println(Arrays.toString(s2.chars().sorted().toArray()));
        System.out.println(isAnagram);

        boolean isAnagramCorrect = Arrays.equals(
                s1.chars().sorted().toArray(),
                s2.chars().sorted().toArray()
        );
        System.out.println(isAnagramCorrect);
    }
}
