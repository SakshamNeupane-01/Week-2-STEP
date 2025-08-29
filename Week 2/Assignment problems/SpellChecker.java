import java.util.Scanner;

public class SpellChecker {

    // a. Input sentence and dictionary
    static String[] dictionary = {"hello", "world", "this", "is", "a", "simple", "spell", "checker", "test"};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String input = scanner.nextLine();

        String[] words = splitSentence(input);
        System.out.printf("%-15s %-15s %-10s %-10s\n", "Original", "Suggestion", "Distance", "Status");

        for (String word : words) {
            String suggestion = findClosestWord(word);
            int distance = suggestion.equals(word) ? 0 : stringDistance(word, suggestion);
            String status = (distance == 0) ? "Correct" : "Misspelled";

            System.out.printf("%-15s %-15s %-10d %-10s\n", word, suggestion, distance, status);
        }

        scanner.close();
    }

    // b. Custom split without split()
    public static String[] splitSentence(String sentence) {
        int len = sentence.length();
        String[] tempWords = new String[len]; // rough max
        int wordStart = -1, count = 0;

        for (int i = 0; i <= len; i++) {
            char ch = (i < len) ? sentence.charAt(i) : ' '; // handle last word
            if (Character.isLetterOrDigit(ch)) {
                if (wordStart == -1) wordStart = i;
            } else {
                if (wordStart != -1) {
                    tempWords[count++] = sentence.substring(wordStart, i).toLowerCase();
                    wordStart = -1;
                }
            }
        }

        // Copy to final-sized array
        String[] words = new String[count];
        for (int i = 0; i < count; i++) {
            words[i] = tempWords[i];
        }

        return words;
    }

    // c. String distance
    public static int stringDistance(String a, String b) {
        int lenA = a.length();
        int lenB = b.length();
        int minLen = Math.min(lenA, lenB);
        int diffCount = Math.abs(lenA - lenB); // insertion/deletion cost

        for (int i = 0; i < minLen; i++) {
            if (a.charAt(i) != b.charAt(i)) {
                diffCount++;
            }
        }

        return diffCount;
    }

    // d. Find closest word
    public static String findClosestWord(String input) {
        String bestMatch = input;
        int minDistance = Integer.MAX_VALUE;

        for (String dictWord : dictionary) {
            int dist = stringDistance(input.toLowerCase(), dictWord.toLowerCase());
            if (dist < minDistance) {
                minDistance = dist;
                bestMatch = dictWord;
            }
        }

        return (minDistance <= 2) ? bestMatch : input; // Suggest only if distance ≤ 2
    }
}
