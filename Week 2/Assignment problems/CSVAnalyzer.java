import java.util.*;

public class CSVAnalyzer {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter CSV-like data (end input with a blank line):");

        StringBuilder input = new StringBuilder();
        while (true) {
            String line = scanner.nextLine();
            if (line.trim().isEmpty()) break;
            input.append(line).append("\n");
        }

        String csvText = input.toString();
        String[][] data = parseCSV(csvText);
        if (data.length < 2) {
            System.out.println("Insufficient data.");
            return;
        }

        cleanData(data);
        analyzeData(data);
    }

    // b. Parse CSV manually using charAt and substring
    public static String[][] parseCSV(String text) {
        List<String[]> rows = new ArrayList<>();
        int i = 0;
        List<String> currentRow = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean inQuotes = false;

        while (i < text.length()) {
            char ch = text.charAt(i);

            if (ch == '"') {
                inQuotes = !inQuotes;
            } else if (ch == ',' && !inQuotes) {
                currentRow.add(field.toString());
                field.setLength(0);
            } else if ((ch == '\n' || ch == '\r') && !inQuotes) {
                if (field.length() > 0 || currentRow.size() > 0) {
                    currentRow.add(field.toString());
                    rows.add(currentRow.toArray(new String[0]));
                    currentRow = new ArrayList<>();
                    field.setLength(0);
                }
            } else {
                field.append(ch);
            }
            i++;
        }

        // Add last row if not already added
        if (field.length() > 0 || currentRow.size() > 0) {
            currentRow.add(field.toString());
            rows.add(currentRow.toArray(new String[0]));
        }

        return rows.toArray(new String[0][0]);
    }

    // c. Validate and clean data
    public static void cleanData(String[][] data) {
        for (int i = 1; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                // Trim whitespace
                data[i][j] = data[i][j].trim();

                // Remove surrounding quotes
                if (data[i][j].startsWith("\"") && data[i][j].endsWith("\"")) {
                    data[i][j] = data[i][j].substring(1, data[i][j].length() - 1);
                }
            }
        }
    }

    // d. Data analysis
    public static void analyzeData(String[][] data) {
        int rows = data.length;
        int cols = data[0].length;
        String[] headers = data[0];
        boolean[] isNumeric = new boolean[cols];
        double[] min = new double[cols];
        double[] max = new double[cols];
        double[] sum = new double[cols];
        int[] count = new int[cols];
        Set<String>[] uniques = new Set[cols];
        int missing = 0;

        for (int j = 0; j < cols; j++) {
            isNumeric[j] = true;
            min[j] = Double.MAX_VALUE;
            max[j] = -Double.MAX_VALUE;
            uniques[j] = new HashSet<>();
        }

        for (int i = 1; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                String val = data[i][j];
                if (val == null || val.isEmpty()) {
                    missing++;
                    continue;
                }

                // Check numeric
                if (isNumeric[j]) {
                    try {
                        double num = Double.parseDouble(val);
                        sum[j] += num;
                        min[j] = Math.min(min[j], num);
                        max[j] = Math.max(max[j], num);
                        count[j]++;
                    } catch (NumberFormatException e) {
                        isNumeric[j] = false;
                    }
                }

                uniques[j].add(val);
            }
        }

        formatOutput(data, isNumeric, min, max, sum, count, uniques, missing);
    }

    // e. Format output using StringBuilder
    public static void formatOutput(String[][] data, boolean[] isNumeric, double[] min, double[] max,
                                    double[] sum, int[] count, Set<String>[] uniques, int missing) {
        int rows = data.length;
        int cols = data[0].length;
        int[] colWidths = new int[cols];

        // Calculate column widths
        for (int j = 0; j < cols; j++) {
            colWidths[j] = data[0][j].length();
            for (int i = 1; i < rows; i++) {
                if (data[i][j] != null)
                    colWidths[j] = Math.max(colWidths[j], data[i][j].length());
            }
        }

        // Print header
        StringBuilder sb = new StringBuilder();
        sb.append("\nFormatted Data Table:\n");
        sb.append("=".repeat(80)).append("\n");

        for (int j = 0; j < cols; j++) {
            sb.append(String.format("| %-" + colWidths[j] + "s ", data[0][j]));
        }
        sb.append("|\n").append("-".repeat(80)).append("\n");

        // Print data rows
        for (int i = 1; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                String cell = (data[i][j] == null || data[i][j].isEmpty()) ? "MISSING" : data[i][j];
                sb.append(String.format("| %-" + colWidths[j] + "s ", cell));
            }
            sb.append("|\n");
        }

        sb.append("=".repeat(80)).append("\n");

        // Column stats
        sb.append("\nColumn Statistics:\n");
        for (int j = 0; j < cols; j++) {
            sb.append("[").append(data[0][j]).append("] ");
            if (isNumeric[j] && count[j] > 0) {
                sb.append(String.format("MIN: %.2f, MAX: %.2f, AVG: %.2f\n",
                        min[j], max[j], sum[j] / count[j]));
            } else {
                sb.append("Unique values: ").append(uniques[j].size()).append("\n");
            }
        }

        // Summary
        generateSummary(data.length - 1, cols, missing, sb);
    }

    // f. Generate summary
    public static void generateSummary(int totalRecords, int totalCols, int missing, StringBuilder sb) {
        int totalFields = totalRecords * totalCols;
        double completeness = 100.0 * (totalFields - missing) / totalFields;

        sb.append("\nSummary Report:\n");
        sb.append("Total records processed: ").append(totalRecords).append("\n");
        sb.append("Total missing/invalid fields: ").append(missing).append("\n");
        sb.append(String.format("Data completeness: %.2f%%\n", completeness));

        System.out.println(sb.toString());
    }
}
