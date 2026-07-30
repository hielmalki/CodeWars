//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String input = "tHe_steAlth_warrior";
        System.out.println(toCamelCase(input));

    }

    static String toCamelCase(String s){
        String[] words = s.split("[_\\-]");
        StringBuilder sb = new StringBuilder();

        for (int i=0; i<words.length; i++) {
            String upperCased = Character.toUpperCase(words[i].charAt(0)) +  words[i].substring(1).toLowerCase();
            if (i == 0){
                sb.append(isToLowercase(words[i]) ? words[i] : upperCased);
            } else {
                sb.append(upperCased);
            }
        }
        return sb.toString();
    }

    static boolean isToLowercase(String s){
        return s.toLowerCase().equals(s);
    }
}