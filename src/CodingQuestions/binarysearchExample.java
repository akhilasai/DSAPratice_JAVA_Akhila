package CodingQuestions;

public class binarysearchExample {


        public static int binarySearch(int[] arr, int target) {
            int left = 0, right = arr.length - 1;

            while (left <= right) {
                int mid = left + (right - left) / 2;
                System.out.println("mid:"+mid + arr.length);
                if (arr[mid] == target) {
                    return mid; // target found
                } else if (arr[mid] < target) {
                    left = mid + 1; // search right half
                } else {
                    right = mid - 1; // search left half
                }
            }

            return -1; // target not found
        }

        public static void main(String[] args) {
            int[] nums = {2, 4, 6, 8, 10, 12, 14};
            int target = 10;

            int result = binarySearch(nums, target);
            if (result != -1) {
                System.out.println("Element found at index: " + result);
            } else {
                System.out.println("Element not found.");
            }
        }
    }


