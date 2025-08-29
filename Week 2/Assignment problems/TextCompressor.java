import java.util.*;

public class TextCompressor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter text to compress:");
        String text = scanner.nextLine();

        // a. Get character frequencies
        Object[] freqResult = countCharFrequency(text);
        char[] uniqueChars = (char[]) freqResult[0];
        int[] frequencies = (int[]) freqResult[1];

        // c. Generate compression codes
        String[][] codeMap = generateCodes(uniqueChars, frequencies);

        // d. Compress
        String compressed = compressText(text, codeMap);

        // e. Decompress
        String decompressed = decompressText(compressed, codeMap);

        // f. Display results
        displayAnalysis(text, compressed, decompressed, uniqueChars, frequencies, codeMap);

        scanner.close();
    }

    // b. Count char frequency without HashMap
    public static Object[] countCharFrequency(String text) {
        char[] chars = new char[text.length()];
        int[] freq = new int[text.length()];
        int uniqueCount = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            boolean found = false;
            for (int j = 0; j < uniqueCount; j++) {
                if (chars[j] == ch) {
                    freq[j]++;
                    found = true;
                    break;
                }
            }
            if (!found) {
                chars[uniqueCount] = ch;
                freq[uniqueCount] = 1;
                uniqueCount++;
            }
        }

        // Trim arrays
        char[] uniqueChars = new char[uniqueCount];
        int[] frequencies = new int[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            uniqueChars[i] = chars[i];
            frequencies[i] = freq[i];
        }

        return new Object[]{uniqueChars, frequencies};
    }

    // c. Generate compression codes (simplified: shorter codes for higher freq)
    public static String[][] generateCodes(char[] chars, int[] freq) {
        int n = chars.length;
        String[][] map = new String[n][2]; // char to code

        // Sort by frequency descending (simple bubble sort)
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (freq[j] < freq[j + 1]) {
                    int tempF = freq[j];
                    freq[j] = freq[j + 1];
                    freq[j + 1] = tempF;

                    char tempC = chars[j];
                    chars[j] = chars[j + 1];
                    chars[j + 1] = tempC;
                }
            }
        }

        // Assign shorter symbols to higher frequency characters
        String[] shortCodes = {"!", "@", "#", "$", "%", "^", "&", "*", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9"};
        int codeCounter = 0;

        for (int i = 0; i < n; i++) {
            String code;
            if (codeCounter < shortCodes.length) {
                code = shortCodes[codeCounter++];
            } else {
                code = "C" + (i - shortCodes.length); // fallback longer codes
            }
            map[i][0] = String.valueOf(chars[i]);
            map[i][1] = code;
        }

        return map;
    }

    // d. Compress text using code map
    public static String compressText(String text, String[][] codeMap) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            String ch = String.valueOf(text.charAt(i));
            for (int j = 0; j < codeMap.length; j++) {
                if (codeMap[j][0].equals(ch)) {
                    sb.append(codeMap[j][1]);
                    break;
                }
            }
        }
        return sb.toString();
    }

    // e. Decompress using map
    public static String decompressText(String compressed, String[][] codeMap) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < compressed.length()) {
            boolean matched = false;
            for (int j = 0; j < codeMap.length; j++) {
                String code = codeMap[j][1];
                if (i + code.length() <= compressed.length() && compressed.substring(i, i + code.length()).equals(code)) {
                    sb.append(codeMap[j][0]);
                    i += code.length();
                    matched = true;
                    break;
                }
            }
            if (!matched) {
                sb.append('?'); // unknown code (should not happen)
                i++;
            }
        }
        return sb.toString();
    }

    // f. Display all analysis
    public static void displayAnalysis(String original, String compressed, String decompressed,
                                       char[] chars, int[] freq, String[][] codeMap) {
        System.out.println("\nCharacter Frequency Table:");
        System.out.printf("%-10s %-10s\n", "Character", "Frequency");
        for (int i = 0; i < chars.length; i++) {
            System.out.printf("%-10s %-10d\n", chars[i], freq[i]);
        }

        System.out.println("\nCompression Mapping:");
        System.out.printf("%-10s %-10s\n", "Character", "Code");
        for (String[] entry : codeMap) {
            System.out.printf("%-10s %-10s\n", entry[0], entry[1]);
        }

        System.out.println("\nText Analysis:");
        System.out.println("Original Text:    " + original);
        System.out.println("Compressed Text:  " + compressed);
        System.out.println("Decompressed Text:" + decompressed);

        double originalSize = original.length();
        double compressedSize = compressed.length();
        double efficiency = ((originalSize - compressedSize) / originalSize) * 100;

        System.out.printf("\nCompression Efficiency: %.2f%%\n", efficiency);
    }
}
