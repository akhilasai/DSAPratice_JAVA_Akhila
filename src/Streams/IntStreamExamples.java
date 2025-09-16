package Streams;

import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.stream.IntStream;

public class IntStreamExamples {
    public static void main(String[] args) {
        System.out.println("Print first 10 natural numbers");
        IntStream.rangeClosed(1,10).forEach(System.out::println);
        System.out.println("Print Even Numbers from 1 to 20");
        IntStream.rangeClosed(1,20).filter(n->n%2==0).forEach(System.out::println);
        System.out.println("Calculate sum of numbers between 1 and 100");
        int sum = IntStream.rangeClosed(1,100).sum();
        System.out.println(sum);
        System.out.println("Count number of prime numbers between 1 and 50");
        long countPrimeNumbers =  IntStream.rangeClosed(2,50)
                .filter(n->IntStream.rangeClosed(2,(int)Math.sqrt(n))
                .allMatch(i-> n%i!=0))
                .count();
        System.out.println(countPrimeNumbers);
        System.out.println("Find factorial of a number using IntStream");
        int factorial = IntStream.rangeClosed(1,5).reduce(1,(a,b)->a*b);
        System.out.println(factorial);
        System.out.println(" Find average of squares of numbers from 1 to 10");
        OptionalDouble average = IntStream.rangeClosed(1,10).map(n->n*2).average();
        System.out.println(average);
        System.out.println("Print numbers divisible by 3 or 5 between 1 and 50");
        IntStream.rangeClosed(1,50)
                .filter(n->(n%3 == 0 || n%5 == 0)).forEach(System.out::println);
        System.out.println("Find the missing number in an array from 1 to N");
        int[] array = {1,2,3,4,5};
        int n=6;
        int sumofarray = IntStream.rangeClosed(1, array.length).sum();
        int sumofn = IntStream.rangeClosed(1,n).sum();
        System.out.println("Missing Number"+ (sumofn - sumofarray));
        System.out.println("Check if an array is a palindrome using IntStream");
        int[] array1 = {1,2,3,2,1};
        boolean isPalindrome = IntStream.rangeClosed(0,array1.length/2)
                .allMatch(i->array1[i]==array1[array1.length -1 - i]);
        System.out.println(isPalindrome?"Palindrome":"Not Palindrome");
        System.out.println("Find the highest number in an array");
        int[] arr = {10, 20, 30, 50, 40};
        OptionalInt max = IntStream.range(0,arr.length)
                 .map(i->arr[i])
                 .peek(System.out::println).max();
        System.out.println(max);
        System.out.println("Find the Second highest number in an array");
        int maxno=0;
        int secmax=0;
//        IntStream.range(0,arr.length)
//                .map(i->{

//                    if(arr[i]>maxno){
//                        secmax = maxno;
//                        maxno = arr[i];
//                        System.out.println(secmax+ " : " +maxno);
//                    } else if(arr[i]>secmax && arr[i]!=maxno){
//                        secmax = arr[i];
//                    }
//                    return secmax;
//                });
//                .forEach(System.out::println);
//        System.out.println(max);



    }
}
