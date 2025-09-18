import java.util.*;

public class NestedLoopFreq {
    public static String[] frequency(String s) {
        char[] arr = s.toCharArray();
        int[] freq = new int[arr.length];
        Arrays.fill(freq, -1);
        for (int i = 0; i < arr.length; i++) {
            if (freq[i] == -1) {
                int count = 1;
                for (int j = i+1; j < arr.length; j++) {
                    if (arr[i] == arr[j]) { count++; freq[j] = 0; }
                }
                freq[i] = count;
            }
        }
        String[] res = new String[arr.length];
        int k = 0;
        for (int i = 0; i < arr.length; i++) {
            if (freq[i] > 0) res[k++] = arr[i]+" : "+freq[i];
        }
        return Arrays.copyOf(res, k);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String[] f = frequency(s);
        for (String str : f) System.out.println(str);
    }
}
