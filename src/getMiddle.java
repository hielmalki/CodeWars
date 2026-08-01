public class getMiddle {

    public static void main(String[] args) {
        System.out.println(getMiddle("testing"));
    }

    public static String getMiddle(String word) {
        int mid = word.length()/2;
        if (word.length() % 2 == 0) {
            return word.toCharArray()[mid-1] + "" + word.toCharArray()[mid];
        } else {
            return word.toCharArray()[mid] + "";
        }
    }
}
