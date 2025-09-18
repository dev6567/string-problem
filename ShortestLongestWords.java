import java.util.Scanner;

public class ShortestLongestWords {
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

    public static String[] shortestAndLongest(String[] words) {
        int min = getLength(words[0]), max = min;
        String shortWord = words[0], longWord = words[0];
        for (int i = 1; i < words.length; i++) {
            int len = getLength(words[i]);
            if (len < min) { min = len; shortWord = words[i]; }
            if (len > max) { max = len; longWord = words[i]; }
        }
        return new String[]{shortWord, longWord};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String[] words = splitWordsCustom(text);
        String[] result = shortestAndLongest(words);
        System.out.println("Shortest: " + result[0]);
        System.out.println("Longest: " + result[1]);
        sc.close();
    }
}
