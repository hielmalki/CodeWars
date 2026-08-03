import java.util.HashSet;
import java.util.Set;

public class Isogram {

    public static void main(String[] args) {
        System.out.print(isIsogram("tesa"));
    }

    public static boolean  isIsogram(String str) {
        char [] chars = str.toLowerCase().toCharArray();
        Set<Character> setList = new HashSet<>();
        for (char c : chars) {
            setList.add(c);
        }

        return setList.size() == chars.length;
    }
}
