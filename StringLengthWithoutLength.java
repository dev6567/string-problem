import java.util.Scanner;

public class StringLengthWithoutLength {
    public static int getStringLength(String s) {
        int count = 0;
        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {}
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        int lenCustom = getStringLength(text);
        int lenBuiltIn = text.length();
        System.out.println("Custom length: " + lenCustom);
        System.out.println("Built-in length: " + lenBuiltIn);
        sc.close();
    }
}
