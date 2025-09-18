import java.util.*;

public class FreqWithUnique {
    public static char[] uniqueChars(String s) {
        char[] res = new char[s.length()];
        int k = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            boolean unique = true;
            for (int j = 0; j < i; j++) if (s.charAt(j) == c) { unique = false; break; }
            if (unique) res[k++] = c;
        }
        return Arrays.copyOf(res, k);
    }
    public static String[][] frequency(String s) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) freq[s.charAt(i)]++;
        char[] uniq = uniqueChars(s);
        String[][] res = new String[uniq.length][2];
        for (int i = 0; i < uniq.length; i++) {
            res[i][0] = String.valueOf(uniq[i]);
            res[i][1] = String.valueOf(freq[uniq[i]]);
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String[][] f = frequency(s);
        for (String[] row : f) System.out.println(row[0]+" : "+row[1]);
    }
}
