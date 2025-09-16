package CodingQuestions;

import java.util.Arrays;
import java.util.List;

 class MountainPathCheck {
    public static void main(String[] args) {
        System.out.println(isValidMountainPath(Arrays.asList(2, 3, 4, 5, 8, 7, 6, 5, 2))); // true
//        System.out.println(isValidMountainPath(Arrays.asList(2, 3, 4, 5, 8, 7, 6, 5, 9, 2))); // false
    }
    public static boolean isValidMountainPath(List<Integer> list) {

        if (list == null || list.size() < 3) return false;

        int n = list.size();
        int i = 0;

        // Ascend
        while (i + 1 < n && list.get(i) < list.get(i + 1)) {
            System.out.println("i:"+i+"list.get(i) < list.get(i + 1)"+(list.get(i) < list.get(i + 1)));
            i++;
        }

        // Check if peak is at the beginning or end
        if (i == 0 || i == n - 1) return false;

        // Descend
        int j = i;
        while (j + 1 < n && list.get(j) > list.get(j + 1)) {
            System.out.println("j:"+j+"list.get(j) > list.get(j + 1):"+(list.get(j) > list.get(j + 1)));
            j++;
        }

        // Check if descended to the starting point and covered the whole list
        return j == n - 1 && list.get(0).equals(list.get(n - 1));
    }
}


