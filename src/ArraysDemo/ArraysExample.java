package ArraysDemo;
import java.util.Arrays;

//sorting, searching, comparing, and filling arrays.
public class ArraysExample {
    public static void main(String[] args) {
        int[] arrayName = new int[10];
        int fillValue = 2;
        System.out.println(Arrays.toString(arrayName));
        Arrays.fill(arrayName, fillValue);
        System.out.println(Arrays.toString(arrayName));
        

        int[] existingArray = {1, 3, 5};
        int newLength = 10;
        int[] newArray = Arrays.copyOf(existingArray, newLength);
        System.out.println(Arrays.toString(newArray));

        int[][] mulitArray = new int[2][3];
        System.out.println(Arrays.deepToString(mulitArray));
    }
}
