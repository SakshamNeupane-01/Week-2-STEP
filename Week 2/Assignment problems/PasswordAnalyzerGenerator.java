import java.util.*;

public class PasswordAnalyzerGenerator {

    static String[] commonPatterns = {"123", "abc", "qwerty", "password", "admin"};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // a. Take input
        System.out.println("Enter number of passwords to analyze:");
        int n = Integer.parseInt(scanner.nextLine());
        String[] passwords = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter password " + (i + 1) + ":");
            passwords[i] = scanner.nextLine();
        }

        // e. Display results
        System.out.printf("%-15s %-7s %-5s %-5s %-5s %-8s %-6s %-10s\n", 
            "Password", "Length", "UC", "LC", "Dig", "Special", "Score", "Strength");

        for (String pwd : passwords) {
            int[] counts = analyzePassword(pwd);
            int score = calculateScore(pwd, counts);
            String strength = strengthLevel(score);
            System.out.printf("%-15s %-7d %-5d %-5d %-5d %-8d %-6d %-10s\n", 
                pwd, pwd.length(), counts[0], counts[1], counts[2], counts[3], score, strength);
        }

        // f. Generate password
        System.out.println("\nDo you want to generate a strong password? (yes/no)");
        if (scanner.nextLine().equalsIgnoreCase("yes")) {
            System.out.println("Enter desired password length (min 8):");
            int length = Integer.parseInt(scanner.nextLine());
            String strongPwd = generateStrongPassword(length);
            System.out.println("Generated Password: " + strongPwd);
        }

        scanner.close();
    }

    // b. Analyze password
    public static int[] analyzePassword(String password) {
        int uc = 0, lc = 0, digits = 0, special = 0;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            int ascii = (int) ch;

            if (ascii >= 65 && ascii <= 90) uc++;
            else if (ascii >= 97 && ascii <= 122) lc++;
            else if (ascii >= 48 && ascii <= 57) digits++;
            else if (ascii >= 33 && ascii <= 126) special++; // printable special chars
        }

        return new int[]{uc, lc, digits, special};
    }

    // c. Calculate score
    public static int calculateScore(String password, int[] counts) {
        int score = 0;
        int length = password.length();

        // i. Length points
        if (length > 8) score += (length - 8) * 2;

        // ii. Character variety
        if (counts[0] > 0) score += 10; // uppercase
        if (counts[1] > 0) score += 10; // lowercase
        if (counts[2] > 0) score += 10; // digits
        if (counts[3] > 0) score += 10; // special

        // iii. Deduct for common patterns
        String lowerPwd = password.toLowerCase();
        for (String pattern : commonPatterns) {
            if (lowerPwd.contains(pattern)) {
                score -= 10;
            }
        }

        return Math.max(score, 0); // prevent negative
    }

    // c.iv Strength label
    public static String strengthLevel(int score) {
        if (score >= 51) return "Strong";
        else if (score >= 21) return "Medium";
        else return "Weak";
    }

    // d. Password generator
    public static String generateStrongPassword(int length) {
        if (length < 8) length = 8; // enforce min length

        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String special = "!@#$%^&*()-_=+[]{}<>?/|";

        Random rand = new Random();
        StringBuilder sb = new StringBuilder();

        // Ensure at least one of each
        sb.append(upper.charAt(rand.nextInt(upper.length())));
        sb.append(lower.charAt(rand.nextInt(lower.length())));
        sb.append(digits.charAt(rand.nextInt(digits.length())));
        sb.append(special.charAt(rand.nextInt(special.length())));

        String all = upper + lower + digits + special;
        for (int i = sb.length(); i < length; i++) {
            sb.append(all.charAt(rand.nextInt(all.length())));
        }

        // Shuffle the characters
        List<Character> chars = new ArrayList<>();
        for (int i = 0; i < sb.length(); i++) {
            chars.add(sb.charAt(i));
        }
        Collections.shuffle(chars);
        StringBuilder shuffled = new StringBuilder();
        for (char c : chars) {
            shuffled.append(c);
        }

        return shuffled.toString();
    }
}
