import java.util.Scanner;

public class CaesarCipher {

    // Encrypts a given string using Caesar Cipher
    public static String encrypt(String text, int shift) {
        StringBuilder encrypted = new StringBuilder();

        for (char ch : text.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                char e = (char) ((ch - 'A' + shift) % 26 + 'A');
                encrypted.append(e);
            } else if (Character.isLowerCase(ch)) {
                char e = (char) ((ch - 'a' + shift) % 26 + 'a');
                encrypted.append(e);
            } else {
                encrypted.append(ch); // Non-alphabetic characters remain unchanged
            }
        }

        return encrypted.toString();
    }

    // Decrypts a string encrypted with Caesar Cipher
    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - (shift % 26)); // Reverse the encryption
    }

    // Displays ASCII values before and after encryption
    public static void displayAsciiMapping(String original, String encrypted) {
        System.out.println("\nCharacter | ASCII (Original) | ASCII (Encrypted)");
        System.out.println("----------|------------------|------------------");
        for (int i = 0; i < original.length(); i++) {
            System.out.printf("    %c     |        %3d       |       %3d%n",
                    original.charAt(i), (int) original.charAt(i), (int) encrypted.charAt(i));
        }
    }

    // Validates whether decrypted text matches original input
    public static boolean validate(String original, String decrypted) {
        return original.equals(decrypted);
    }

    // Main function
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text to encrypt: ");
        String originalText = scanner.nextLine();

        System.out.print("Enter shift value (e.g. 3): ");
        int shift = scanner.nextInt();

        String encryptedText = encrypt(originalText, shift);
        String decryptedText = decrypt(encryptedText, shift);

        System.out.println("\nOriginal Text: " + originalText);
        System.out.println("Encrypted Text: " + encryptedText);
        System.out.println("Decrypted Text: " + decryptedText);

        displayAsciiMapping(originalText, encryptedText);

        System.out.println("\nDecryption " + (validate(originalText, decryptedText) ? "Successful ✅" : "Failed ❌"));
    }
}
