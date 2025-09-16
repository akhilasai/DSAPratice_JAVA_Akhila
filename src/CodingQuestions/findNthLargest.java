package CodingQuestions;

import java.util.Arrays;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class findNthLargest {
    public static int findNthLargest(int[] arr, int n) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : arr) {
            minHeap.offer(num);
            System.out.println(minHeap.poll() + " " + minHeap);
            if (minHeap.size() > n) minHeap.poll();
        }
        return minHeap.peek();
    }
    public static int findNthLargestUsingSorting(int[] arr, int n) {
        Set<Integer> set = new HashSet<>();
        for(int num:arr){
            if(set.add(num)){
                set.add(num);
            }
        }
        int[] newArray = new int[5];
        int k=0;
        for(int num:set){
            newArray[k++] = num;
        }
        System.out.println(set);
        System.out.println(Arrays.toString(newArray));
        for(int i=0;i<newArray.length;i++){
            for(int j=0;j<newArray.length;j++){
                if(newArray[i]>newArray[j]){
                    int temp = newArray[i];
                    newArray[i] = newArray[j];
                    newArray[j] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(newArray));
        int nthLargest = 0;
        for(int q=1;q<newArray.length;q++){
            if(q==n){
                nthLargest = newArray[q];
            }
        }
        return nthLargest;

    }
    public static void main(String[] args) {
        int[] arr = {3,4,5,12,2,3,4};
        int n=2;
        System.out.println(findNthLargestUsingSorting(arr,n));
    }
}
