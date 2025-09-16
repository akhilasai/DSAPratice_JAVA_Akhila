import java.util.Arrays;
import java.util.List;

public class SecondLargest {
    public static void main(String args[]){
        int largest = 0;
        int sec_largest = 0;
//        List<Integer> arr = Arrays.asList(90,95,80,95,56);
        int[] arr = new int[] {95,80,95,56};
        for (int i : arr) {
            System.out.println( "For " + i );
            if (i > largest) {
                sec_largest = largest;
                largest = i;
                System.out.println("i" + i + sec_largest + largest);
            } else if (i >= sec_largest && i < largest) {
                sec_largest = i;
                System.out.println( "else " +sec_largest );
            }
        }
    }
}
