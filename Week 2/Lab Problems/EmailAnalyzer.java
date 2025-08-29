import java.util.*;

public class EmailAnalyzer {

    // Class to store information for each email
    static class EmailInfo {
        String email;
        String username;
        String domain;
        String domainName;
        String extension;
        boolean isValid;

        EmailInfo(String email) {
            this.email = email;
            this.isValid = validateEmail(email);

            if (isValid) {
                extractComponents();
            }
        }

        // Validate email format
        private boolean validateEmail(String email) {
            int atIndex = email.indexOf('@');
            int lastAtIndex = email.lastIndexOf('@');

            if (atIndex == -1 || atIndex != lastAtIndex) return false;

            int dotIndex = email.indexOf('.', atIndex);
            if (dotIndex == -1) return false;

            String username = email.substring(0, atIndex);
            String domain = email.substring(atIndex + 1);

            return !username.isEmpty() && !domain.isEmpty();
        }

        // Extract components using substring() and indexOf()
        private void extractComponents() {
            int atIndex = email.indexOf('@');
            username = email.substring(0, atIndex);
            domain = email.substring(atIndex + 1);

            int dotIndex = domain.lastIndexOf('.');
            if (dotIndex != -1 && dotIndex < domain.length() - 1) {
                domainName = domain.substring(0, dotIndex);
                extension = domain.substring(dotIndex + 1);
            } else {
                domainName = domain;
                extension = "";
            }
        }
    }

    // Analyze email list and print results
    public static void analyzeEmails(List<String> emails) {
        List<EmailInfo> emailInfos = new ArrayList<>();
        Map<String, Integer> domainCount = new HashMap<>();

        int validCount = 0;
        int totalUsernameLength = 0;

        for (String email : emails) {
            EmailInfo info = new EmailInfo(email.trim());
            emailInfos.add(info);

            if (info.isValid) {
                validCount++;
                totalUsernameLength += info.username.length();

                domainCount.put(info.domain,
                        domainCount.getOrDefault(info.domain, 0) + 1);
            }
        }

        int invalidCount = emails.size() - validCount;
        double avgUsernameLength = validCount == 0 ? 0 : (double) totalUsernameLength / validCount;

        String mostCommonDomain = domainCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey).orElse("N/A");

        // Display table
        System.out.printf("%-30s %-15s %-20s %-15s %-10s %-10s%n",
                "Email", "Username", "Domain", "Domain Name", "Extension", "Valid?");
        System.out.println("----------------------------------------------------------------------------------------------");

        for (EmailInfo info : emailInfos) {
            System.out.printf("%-30s %-15s %-20s %-15s %-10s %-10s%n",
                    info.email,
                    info.username != null ? info.username : "-",
                    info.domain != null ? info.domain : "-",
                    info.domainName != null ? info.domainName : "-",
                    info.extension != null ? info.extension : "-",
                    info.isValid ? "Yes" : "No");
        }

        // Summary
        System.out.println("\nSummary:");
        System.out.println("Total Emails: " + emails.size());
        System.out.println("Valid Emails: " + validCount);
        System.out.println("Invalid Emails: " + invalidCount);
        System.out.printf("Average Username Length: %.2f%n", avgUsernameLength);
        System.out.println("Most Common Domain: " + mostCommonDomain);
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<String> emails = new ArrayList<>();
        System.out.print("Enter number of emails to process: ");
        int count = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter email addresses:");
        for (int i = 0; i < count; i++) {
            String email = scanner.nextLine();
            emails.add(email);
        }

        analyzeEmails(emails);
    }
}
