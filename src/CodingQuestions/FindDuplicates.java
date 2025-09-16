package CodingQuestions;

import java.util.*;

public class FindDuplicates {
    public static void printDuplicates(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int num : arr) {
            System.out.println("set.add(num)"+ set.add(num));
            if (!set.add(num)) System.out.println("Duplicate: " + num);
        }
    }

    public static void main(String[] args) {
        int[] arr = {2,4,5,3,6,2,4,2};
        printDuplicates(arr);

        List<String> list = Arrays.asList("Java", "Python", "Java");
        Set<String> set = new LinkedHashSet<>(list);
        System.out.println(set);

        List<Integer> list1 = Arrays.asList(1,2,3,4,3,2,5);
        Set<Integer> set1 = new LinkedHashSet<>(list1);
        System.out.println(set1);

    }
}
