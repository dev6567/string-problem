import java.util.Scanner;
public class ToLowerCaseDemo {
    public static String toLowerCaseCharAt(String s) {
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z') c = (char)(c + 32);
            result += c;
        }
        return result;
    }
    public static boolean compareStringsCharAt(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        for (int i = 0; i < s1.length(); i++) if (s1.charAt(i) != s2.charAt(i)) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String lower1 = toLowerCaseCharAt(text);
        String lower2 = text.toLowerCase();
        System.out.println(compareStringsCharAt(lower1, lower2));
    }
}
