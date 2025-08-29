import java.util.*;

public class TextBasedCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter number of expressions to evaluate:");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter expression " + (i + 1) + ":");
            String expr = scanner.nextLine().replaceAll("\\s+", ""); // remove all spaces

            if (!validateExpression(expr)) {
                System.out.println("Invalid expression. Only digits, +, -, *, /, and parentheses are allowed.");
                continue;
            }

            StringBuilder steps = new StringBuilder();
            String finalExpr = expr;
            int result;

            try {
                result = evaluateWithParentheses(finalExpr, steps);
                displaySteps(expr, steps.toString(), result);
            } catch (Exception e) {
                System.out.println("Error during evaluation: " + e.getMessage());
            }
        }

        scanner.close();
    }

    // b. Validate expression
    public static boolean validateExpression(String expr) {
        int openParens = 0;
        char prev = ' ';
        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);
            int ascii = (int) ch;

            if ((ascii >= 48 && ascii <= 57) || "+-*/()".indexOf(ch) >= 0) {
                if (ch == '(') openParens++;
                if (ch == ')') openParens--;
                if (openParens < 0) return false;

                // Prevent invalid sequences like "++" or "*/"
                if ("+-*/".indexOf(ch) >= 0 && (i == 0 || "+-*/".indexOf(prev) >= 0)) {
                    return false;
                }

                prev = ch;
            } else {
                return false; // invalid character
            }
        }

        return openParens == 0;
    }

    // c. Parse numbers and operators
    public static Object[] parseExpression(String expr) {
        List<Integer> numbers = new ArrayList<>();
        List<Character> operators = new ArrayList<>();
        int i = 0;

        while (i < expr.length()) {
            char ch = expr.charAt(i);
            if (Character.isDigit(ch)) {
                int j = i;
                while (j < expr.length() && Character.isDigit(expr.charAt(j))) {
                    j++;
                }
                int number = Integer.parseInt(expr.substring(i, j));
                numbers.add(number);
                i = j;
            } else {
                operators.add(ch);
                i++;
            }
        }

        return new Object[]{numbers, operators};
    }

    // d. Evaluate expression by precedence
    public static int evaluateExpression(String expr, StringBuilder steps) {
        Object[] parsed = parseExpression(expr);
        List<Integer> numbers = (List<Integer>) parsed[0];
        List<Character> operators = (List<Character>) parsed[1];

        // First pass: handle * and /
        for (int i = 0; i < operators.size(); ) {
            char op = operators.get(i);
            if (op == '*' || op == '/') {
                int a = numbers.get(i);
                int b = numbers.get(i + 1);
                int res = (op == '*') ? a * b : a / b;
                steps.append(a + " " + op + " " + b + " = " + res + "\n");

                numbers.set(i, res);
                numbers.remove(i + 1);
                operators.remove(i);
            } else {
                i++;
            }
        }

        // Second pass: handle + and -
        int result = numbers.get(0);
        for (int i = 0; i < operators.size(); i++) {
            int b = numbers.get(i + 1);
            char op = operators.get(i);
            int oldResult = result;
            if (op == '+') result += b;
            if (op == '-') result -= b;
            steps.append(oldResult + " " + op + " " + b + " = " + result + "\n");
        }

        return result;
    }

    // e. Handle parentheses
    public static int evaluateWithParentheses(String expr, StringBuilder steps) {
        while (expr.contains("(")) {
            int end = expr.indexOf(")");
            int start = expr.lastIndexOf("(", end);

            String subExpr = expr.substring(start + 1, end);
            int subResult = evaluateExpression(subExpr, steps);

            steps.append("Evaluating (" + subExpr + ") = " + subResult + "\n");

            expr = expr.substring(0, start) + subResult + expr.substring(end + 1);
        }

        return evaluateExpression(expr, steps);
    }

    // f. Display steps
    public static void displaySteps(String original, String steps, int result) {
        System.out.println("\nCalculation Steps:");
        System.out.println("Original Expression: " + original);
        System.out.println("Evaluation Steps:\n" + steps);
        System.out.println("Final Result: " + result);
    }
}
