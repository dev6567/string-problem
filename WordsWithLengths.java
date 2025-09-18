import java.util.Scanner;

public class WordsWithLengths {
    public static String[] splitWordsCustom(String text) {
        int count = 1;
        for (int i = 0; i < text.length(); i++)
            if (text.charAt(i) == ' ') count++;
        String[] words = new String[count];
        int index = 0, start = 0;
        for (int i = 0; i <= text.length(); i++) {
            if (i == text.length() || text.charAt(i) == ' ') {
                words[index++] = text.substring(start, i);
                start = i + 1;
            }
        }
        return words;
    }

    public static int getLength(String s) {
        int len = 0;
        try { while (true) { s.charAt(len); len++; } }
        catch (StringIndexOutOfBoundsException e) {}
        return len;
    }

    public static String[][] wordsAndLengths(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(getLength(words[i]));
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String[] words = splitWordsCustom(text);
        String[][] table = wordsAndLengths(words);
        for (int i = 0; i < table.length; i++)
            System.out.println(table[i][0] + "\t" + Integer.parseInt(table[i][1]));
        sc.close();
    }
}
