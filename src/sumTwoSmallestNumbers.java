import java.util.Arrays;

public class sumTwoSmallestNumbers {
    public static void main(String[] args) {
        System.out.println(sumTwoSmallestNumbers(new long []{ 5,  8, 12, 19, 22}));
    }

    public static long sumTwoSmallestNumbers(long[] numbers) {
        Arrays.sort(numbers);
        return numbers[0] + numbers[1];
    }
}
