import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesArray {

    public static void main(String[] args) {
    int[] arr = {1,2,3,2,4};
    Set<Integer> setArray = new LinkedHashSet<>();
    for(int i:arr){
       setArray.add(i);
    }
        System.out.println(setArray);
    }
}
