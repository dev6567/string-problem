import java.util.Scanner;

public class TrimCustom {
    public static int[] trimIndices(String s) {
        int start = 0, end = s.length() - 1;
        while (start <= end && s.charAt(start) == ' ') start++;
        while (end >= start && s.charAt(end) == ' ') end--;
        return new int[]{start, end};
    }

    public static String substringCharAt(String s, int start, int end) {
        String result = "";
        for (int i = start; i <= end; i++) result += s.charAt(i);
        return result;
    }

    public static boolean compareStringsCharAt(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        for (int i = 0; i < s1.length(); i++)
            if (s1.charAt(i) != s2.charAt(i)) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        int[] indices = trimIndices(text);
        String trimmedCustom = substringCharAt(text, indices[0], indices[1]);
        String trimmedBuiltIn = text.trim();
        System.out.println(compareStringsCharAt(trimmedCustom, trimmedBuiltIn));
        sc.close();
    }
}
