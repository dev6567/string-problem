import java.util.Scanner;

public class SplitTextCustom {
    public static String[] splitWordsCustom(String text) {
        int count = 1;
        for (int i = 0; i < text.length(); i++)
            if (text.charAt(i) == ' ') count++;

        String[] words = new String[count];
        int wordIndex = 0, start = 0;
        for (int i = 0; i <= text.length(); i++) {
            if (i == text.length() || text.charAt(i) == ' ') {
                words[wordIndex++] = text.substring(start, i);
                start = i + 1;
            }
        }
        return words;
    }

    public static boolean compareArrays(String[] a1, String[] a2) {
        if (a1.length != a2.length) return false;
        for (int i = 0; i < a1.length; i++)
            if (!a1[i].equals(a2[i])) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String[] wordsCustom = splitWordsCustom(text);
        String[] wordsBuiltIn = text.split(" ");
        System.out.println(compareArrays(wordsCustom, wordsBuiltIn));
        sc.close();
    }
}
