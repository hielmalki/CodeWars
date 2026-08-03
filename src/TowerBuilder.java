import java.util.Arrays;

public class TowerBuilder {

    public static void main(String[] args) {
        String [] arr = towerBuilderMap(10);
        for (String str : arr) {
            System.out.println("#" + str + "#");
        }
    }

    public static String[] towerBuilderMap(int n) {
        String [] arr = new String[n];
        // Anzahl der * in EG
        int num = n - 1 + n;
        StringBuilder sb = new StringBuilder("*".repeat(num));
        arr[n-1] = sb.toString();
        int index = 0;
        for (int i = n-2; i >= 0; i--){
            sb.setCharAt(num-1, ' ');
            sb.setCharAt(index, ' ');
            index++;
            num--;
            arr[i] = sb.toString();
        }
        return arr;
    }

    public static String[] towerBuilder(int n) {
        String [] arr = new String[n];

        // Anzahl der * in EG
        int num = n - 1 + n;

        // Anzahl der Sterne Anfang des Arrays
        int stars = 1;

        // Anzahl der Leerzeichen pro Seite am Anfang des Arrays
        int spaces = ( num - 1 ) / 2;

        for (int i=0; i<=n-1; i++){

            String s = " ".repeat(spaces-i) + "*".repeat(stars) + " ".repeat(spaces-i);
            arr[i] = s;
            stars += 2;
        }
        return arr;
    }
}
