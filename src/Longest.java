import java.util.*;

import static java.util.Arrays.stream;

public class Longest {


    public static void main(String[] args) {
        String r = longest("aretheyhere", "yestheyarehere");
        System.out.println(r);

        System.out.println(r.equals("aehrsty"));
    }

    public static String longest (String s1, String s2) {
        Set<Character> setList = new TreeSet<>();
        for (char s : (s1 + s2).toCharArray()) {
            setList.add(s);
        }

        StringBuilder sb = new StringBuilder();
        for (char s : setList) {
            sb.append(s);
        }

        return sb.toString();
    }

}
