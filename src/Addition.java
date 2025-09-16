import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Addition {
    public static void main(String args[]){
        //Add 2 nums using lambda expression
        Sum sum= Integer::sum;// (n1,n2)->n1+n2
        System.out.println(sum.add(2,3));

        List<Integer> integers = Arrays.asList(1, 4, 5, 7, 8);
        int total = 0;
        long startTime = System.currentTimeMillis();
        for(int num:integers){
            total = total + num;
        }
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        System.out.println("Execution time: " + duration + " milliseconds");

        System.out.println(total);

        // optimize the above code
        int integer = 2345;
        int sums = 0;
        int rem;
        int num = integer;
        long startTime1 = System.currentTimeMillis();
        while(num != 0){
            rem = num%10;
            sums = sums + rem;
            num = num/10;
        }
        System.out.println("sums:"+sums);
        long endTime1 = System.currentTimeMillis();
        long duration1 = endTime - startTime;

        System.out.println("Execution time: " + duration1 + " milliseconds");
    }
    @FunctionalInterface
    interface Sum {
        int add(int a, int b);
    }
}
