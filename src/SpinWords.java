public class SpinWords {

    public static void main(String[] args) {
        System.out.println(spinWords("my Followers are the best"));
    }


    public static String spinWords(String sentence) {
        if ( sentence.isEmpty() || sentence == null ) throw new IllegalArgumentException("String is empty or null");
        String[] words = sentence.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            sb.append( word.length() >= 5 ? reverseWord(word) : word);
            sb.append(" ");
        }
        return sb.toString().stripTrailing();
    }

    static String reverseWord(String s){
        String[] splitedString = s.split("(?!^)");
        StringBuilder sb = new StringBuilder();
        for (int i=splitedString.length-1; i >= 0; i--){
            sb.append(splitedString[i]);
        }
        return sb.toString();
    }

    static boolean has5OrMoreLetters(String s) {
        return s.length() >= 5;
    }
}
