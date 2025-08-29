import java.util.*;

public class TextFormatter {

    // Method to manually split text into words (no .split())
    public static List<String> splitIntoWords(String text) {
        List<String> words = new ArrayList<>();
        int start = 0;
        for (int i = 0; i <= text.length(); i++) {
            if (i == text.length() || text.charAt(i) == ' ') {
                if (start != i) {
                    words.add(text.substring(start, i));
                }
                start = i + 1;
            }
        }
        return words;
    }

    // Method to justify text using StringBuilder
    public static List<String> justifyText(List<String> words, int width) {
        List<String> lines = new ArrayList<>();
        int i = 0;

        while (i < words.size()) {
            int lineLen = 0;
            int j = i;
            while (j < words.size() && lineLen + words.get(j).length() + (j - i) <= width) {
                lineLen += words.get(j).length();
                j++;
            }

            int spaces = width - lineLen;
            int gaps = j - i - 1;

            StringBuilder line = new StringBuilder();
            if (gaps == 0 || j == words.size()) {
                for (int k = i; k < j; k++) {
                    line.append(words.get(k));
                    if (k != j - 1) line.append(" ");
                }
                while (line.length() < width) line.append(" ");
            } else {
                int evenSpace = spaces / gaps;
                int extra = spaces % gaps;

                for (int k = i; k < j; k++) {
                    line.append(words.get(k));
                    if (k != j - 1) {
                        int spaceCount = evenSpace + (k - i < extra ? 1 : 0);
                        line.append(" ".repeat(spaceCount));
                    }
                }
            }

            lines.add(line.toString());
            i = j;
        }
        return lines;
    }

    // Method to center align text using StringBuilder
    public static List<String> centerAlignText(List<String> words, int width) {
        List<String> lines = new ArrayList<>();
        StringBuilder line = new StringBuilder();
        int i = 0;

        while (i < words.size()) {
            if (line.length() + words.get(i).length() + (line.length() == 0 ? 0 : 1) <= width) {
                if (line.length() != 0) line.append(" ");
                line.append(words.get(i));
                i++;
            } else {
                lines.add(centerLine(line.toString(), width));
                line.setLength(0);
            }
        }

        if (line.length() > 0) {
            lines.add(centerLine(line.toString(), width));
        }

        return lines;
    }

    // Center a single line
    public static String centerLine(String line, int width) {
        int totalPadding = width - line.length();
        int leftPad = totalPadding / 2;
        return " ".repeat(leftPad) + line;
    }

    // String concatenation-based justification (for comparison)
    public static List<String> justifyWithStringConcat(List<String> words, int width) {
        List<String> lines = new ArrayList<>();
        int i = 0;

        while (i < words.size()) {
            int lineLen = 0;
            int j = i;
            while (j < words.size() && lineLen + words.get(j).length() + (j - i) <= width) {
                lineLen += words.get(j).length();
                j++;
            }

            int spaces = width - lineLen;
            int gaps = j - i - 1;
            String line = "";

            if (gaps == 0 || j == words.size()) {
                for (int k = i; k < j; k++) {
                    line += words.get(k);
                    if (k != j - 1) line += " ";
                }
                while (line.length() < width) line += " ";
            } else {
                int evenSpace = spaces / gaps;
                int extra = spaces % gaps;

                for (int k = i; k < j; k++) {
                    line += words.get(k);
                    if (k != j - 1) {
                        int spaceCount = evenSpace + (k - i < extra ? 1 : 0);
                        line += " ".repeat(spaceCount);
                    }
                }
            }

            lines.add(line);
            i = j;
        }

        return lines;
    }

    // Display formatted text with line numbers and char count
    public static void displayFormattedText(String label, List<String> lines) {
        System.out.println("\n=== " + label + " ===");
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            System.out.printf("Line %2d (%2d chars): %s%n", i + 1, line.length(), line);
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input
        System.out.print("Enter the text to format: ");
        String text = scanner.nextLine();

        System.out.print("Enter desired line width: ");
        int width = scanner.nextInt();

        // Step 1: Split text manually
        List<String> words = splitIntoWords(text);

        // Step 2: Justify using StringBuilder
        long startSB = System.nanoTime();
        List<String> justifiedSB = justifyText(words, width);
        long endSB = System.nanoTime();

        // Step 3: Justify using String Concatenation
        long startStr = System.nanoTime();
        List<String> justifiedStr = justifyWithStringConcat(words, width);
        long endStr = System.nanoTime();

        // Step 4: Center Align using StringBuilder
        List<String> centeredText = centerAlignText(words, width);

        // Display all
        System.out.println("\n=== Original Text ===");
        System.out.println(text);

        displayFormattedText("Left Justified (StringBuilder)", justifiedSB);
        displayFormattedText("Center Aligned (StringBuilder)", centeredText);

        // Performance analysis
        System.out.println("\n=== Performance Comparison ===");
        System.out.printf("StringBuilder Justification Time: %,d ns%n", (endSB - startSB));
        System.out.printf("String Concatenation Justification Time: %,d ns%n", (endStr - startStr));
        if ((endSB - startSB) < (endStr - startStr)) {
            System.out.println("➡ StringBuilder is more efficient.");
        } else {
            System.out.println("➡ String Concatenation is more efficient (surprisingly).");
        }
    }
}
