import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class HighAndLow {


    public static void main(String[] args) {
        System.out.println(highAndLow("8 3 -5 42 -1 0 0 -9 4 7 4 -4"));
    }

    public static String highAndLow(String numbers) {
        String [] conStrings = numbers.split(" ");
        int max = Integer.parseInt(conStrings[0]);
        int min = max;
        for (String s: conStrings) {
            int num = Integer.parseInt(s);
            if (num < min) min = num;
            if (num > max) max = num;
        }

        return max + " " + min;
    }
}
