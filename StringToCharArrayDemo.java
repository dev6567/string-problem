import java.util.Scanner;
public class StringToCharArrayDemo {
    public static char[] stringToCharArray(String s) {
        char[] arr = new char[s.length()];
        for (int i = 0; i < s.length(); i++) arr[i] = s.charAt(i);
        return arr;
    }
    public static boolean compareCharArrays(char[] a1, char[] a2) {
        if (a1.length != a2.length) return false;
        for (int i = 0; i < a1.length; i++) if (a1[i] != a2[i]) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String t = sc.next();
        char[] arr1 = stringToCharArray(t);
        char[] arr2 = t.toCharArray();
        System.out.println(compareCharArrays(arr1, arr2));
    }
}
