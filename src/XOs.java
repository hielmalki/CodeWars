import java.util.ArrayList;
import java.util.List;

public class XOs {

    public static void main(String[] args) {
        System.out.print(getXO("xXzO"));

    }

    public static boolean getXO (String str) {
        int xCounter = 0, oCounter = 0;
        for (char c : str.toLowerCase().toCharArray()) {
            if ('x' == c) xCounter++;
            if ('o' == c) oCounter++;

        }
        return xCounter == oCounter;
    }
}
