import java.util.*;

public class CharFrequency {
    public static String[][] frequency(String s) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) freq[s.charAt(i)]++;
        String[][] res = new String[s.length()][2];
        int k = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (freq[c] != 0) {
                res[k][0] = String.valueOf(c);
                res[k][1] = String.valueOf(freq[c]);
                freq[c] = 0;
                k++;
            }
        }
        return Arrays.copyOf(res, k);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String[][] f = frequency(s);
        for (String[] row : f) System.out.println(row[0]+" : "+row[1]);
    }
}
