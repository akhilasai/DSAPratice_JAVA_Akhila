package Streams;

public class Armstrong {
    public static void main(String[] args) {
        int num = 153;
        int length = String.valueOf(num).length();
        System.out.println(String.valueOf(num) + " " +length);
        int sum = String.valueOf(num).chars()
                .map(i->(int)Math.pow(Character.getNumericValue(i),length))
                .sum();
        boolean isArmstrong = sum == num;
        System.out.println(isArmstrong);

    }
}
