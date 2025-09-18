import java.util.Scanner;
public class ToUpperCaseDemo {
    public static String toUpperCaseCharAt(String s) {
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'a' && c <= 'z') c = (char)(c - 32);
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
        String upper1 = toUpperCaseCharAt(text);
        String upper2 = text.toUpperCase();
        System.out.println(compareStringsCharAt(upper1, upper2));
    }
}
