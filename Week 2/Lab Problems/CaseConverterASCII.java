import java.util.Scanner;

public class CaseConverterASCII {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ASCII CASE CONVERTER ===");
        System.out.print("Enter a sentence: ");
        String input = scanner.nextLine();

        String upperManual = toUpperCaseManual(input);
        String lowerManual = toLowerCaseManual(input);
        String titleManual = toTitleCaseManual(input);

        String upperBuiltIn = input.toUpperCase();
        String lowerBuiltIn = input.toLowerCase();

        // Output in tabular format
        System.out.println("\n--- CONVERSION RESULTS ---");
        System.out.printf("%-20s | %s\n", "Conversion", "Result");
        System.out.println("--------------------------|-------------------------------");
        System.out.printf("%-20s | %s\n", "Original", input);
        System.out.printf("%-20s | %s\n", "Manual UPPERCASE", upperManual);
        System.out.printf("%-20s | %s\n", "Built-in UPPERCASE", upperBuiltIn);
        System.out.printf("%-20s | %s\n", "Manual lowercase", lowerManual);
        System.out.printf("%-20s | %s\n", "Built-in lowercase", lowerBuiltIn);
        System.out.printf("%-20s | %s\n", "Manual Title Case", titleManual);

        // Comparison
        System.out.println("\n--- COMPARISON RESULTS ---");
        System.out.println("Uppercase match: " + upperManual.equals(upperBuiltIn));
        System.out.println("Lowercase match: " + lowerManual.equals(lowerBuiltIn));

        scanner.close();
    }

    // b. Convert character to uppercase using ASCII
    public static char toUpperCaseChar(char c) {
        if (c >= 'a' && c <= 'z') {
            return (char)(c - 32);
        }
        return c;
    }

    // c. Convert character to lowercase using ASCII
    public static char toLowerCaseChar(char c) {
        if (c >= 'A' && c <= 'Z') {
            return (char)(c + 32);
        }
        return c;
    }

    // Convert entire string to uppercase manually
    public static String toUpperCaseManual(String text) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            result.append(toUpperCaseChar(c));
        }
        return result.toString();
    }

    // Convert entire string to lowercase manually
    public static String toLowerCaseManual(String text) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            result.append(toLowerCaseChar(c));
        }
        return result.toString();
    }

    // d. Convert to Title Case manually
    public static String toTitleCaseManual(String text) {
        StringBuilder result = new StringBuilder();
        boolean startOfWord = true;

        for (char c : text.toCharArray()) {
            if (Character.isWhitespace(c)) {
                result.append(c);
                startOfWord = true;
            } else {
                if (startOfWord) {
                    result.append(toUpperCaseChar(c));
                    startOfWord = false;
                } else {
                    result.append(toLowerCaseChar(c));
                }
            }
        }

        return result.toString();
    }
}
