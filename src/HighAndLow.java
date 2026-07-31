import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class HighAndLow {


    public static void main(String[] args) {
        System.out.println(highAndLow("8 3 -5 42 -1 0 0 -9 4 7 4 -4"));
    }

    public static String highAndLow(String numbers) {
        String [] conStrings = numbers.split(" ");
        TreeSet<Integer> treeSet = new TreeSet<>();
        for (String s: conStrings) {
            treeSet.add(Integer.parseInt(s));
        }

        return treeSet.last() + " " + treeSet.first();
    }
}
