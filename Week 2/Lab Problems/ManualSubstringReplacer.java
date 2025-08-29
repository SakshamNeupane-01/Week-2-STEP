import java.util.*;

public class ManualSubstringReplacer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input
        System.out.println("=== SUBSTRING FIND & REPLACE ===");
        System.out.print("Enter the main text: ");
        String text = scanner.nextLine();

        System.out.print("Enter the substring to find: ");
        String toFind = scanner.nextLine();

        System.out.print("Enter the replacement substring: ");
        String toReplace = scanner.nextLine();

        // Find positions
        List<Integer> positions = findAllOccurrences(text, toFind);

        // Manual replacement
        String manuallyReplaced = manualReplace(text, toFind, toReplace, positions);

        // Built-in replace for comparison
        String builtInReplaced = text.replace(toFind, toReplace);

        // Comparison
        boolean isEqual = compareResults(manuallyReplaced, builtInReplaced);

        // Output
        System.out.println("\n--- RESULTS ---");
        System.out.println("Manual Replacement: " + manuallyReplaced);
        System.out.println("Built-in Replacement: " + builtInReplaced);
        System.out.println("Match with built-in: " + isEqual);

        scanner.close();
    }

    // a + b. Find all occurrences using indexOf in a loop
    public static List<Integer> findAllOccurrences(String text, String toFind) {
        List<Integer> positions = new ArrayList<>();
        int index = text.indexOf(toFind);
        while (index != -1) {
            positions.add(index);
            index = text.indexOf(toFind, index + toFind.length());
        }
        return positions;
    }

    // c. Manual replacement using charAt and skipping
    public static String manualReplace(String text, String toFind, String toReplace, List<Integer> positions) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        int findLength = toFind.length();
        Set<Integer> posSet = new HashSet<>(positions); // For quick lookup

        int skipUntil = -1;

        while (i < text.length()) {
            if (positions.contains(i)) {
                result.append(toReplace);
                i += findLength;
            } else {
                result.append(text.charAt(i));
                i++;
            }
        }

        return result.toString();
    }

    // d. Compare result with built-in replace()
    public static boolean compareResults(String manual, String builtIn) {
        return manual.equals(builtIn);
    }
}
