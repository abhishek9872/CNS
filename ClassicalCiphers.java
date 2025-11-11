import java.util.*;

public class ClassicalCiphers {

    // ---------- 1. Caesar Cipher ----------
    public static String caesarEncrypt(String text, int key) {
        StringBuilder result = new StringBuilder();
        text = text.toUpperCase();

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c))
                result.append((char) (((c - 'A' + key) % 26) + 'A'));
            else
                result.append(c);
        }
        return result.toString();
    }

    public static String caesarDecrypt(String text, int key) {
        return caesarEncrypt(text, 26 - (key % 26)); // reverse shift
    }

    // ---------- 2. Vigenere Cipher ----------
    public static String vigenereEncrypt(String text, String key) {
        StringBuilder result = new StringBuilder();
        text = text.toUpperCase();
        key = key.toUpperCase();

        for (int i = 0, j = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                int shift = key.charAt(j) - 'A';
                char ch = (char) (((c - 'A' + shift) % 26) + 'A');
                result.append(ch);
                j = (j + 1) % key.length();
            } else result.append(c);
        }
        return result.toString();
    }

    public static String vigenereDecrypt(String text, String key) {
        StringBuilder result = new StringBuilder();
        text = text.toUpperCase();
        key = key.toUpperCase();

        for (int i = 0, j = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                int shift = key.charAt(j) - 'A';
                char ch = (char) (((c - 'A' - shift + 26) % 26) + 'A');
                result.append(ch);
                j = (j + 1) % key.length();
            } else result.append(c);
        }
        return result.toString();
    }

    // ---------- 3. Vernam Cipher (XOR-based) ----------
    public static String vernamEncrypt(String text, String key) {
        StringBuilder result = new StringBuilder();
        text = text.toUpperCase();
        key = key.toUpperCase();

        for (int i = 0; i < text.length(); i++) {
            int t = text.charAt(i) - 'A';
            int k = key.charAt(i) - 'A';
            int xor = (t ^ k) % 26;
            result.append((char) (xor + 'A'));
        }
        return result.toString();
    }

    public static String vernamDecrypt(String text, String key) {
        // Same as encryption since XOR is reversible
        return vernamEncrypt(text, key);
    }

    // ---------- 4. One-Time Pad Cipher ----------
    public static String oneTimePadEncrypt(String text, String key) {
        return vernamEncrypt(text, key);
    }

    public static String oneTimePadDecrypt(String text, String key) {
        return vernamDecrypt(text, key);
    }

    // ---------- 5. Rail Fence Cipher ----------
    public static String railFenceEncrypt(String text, int rails) {
        if (rails <= 1) return text;
        text = text.replaceAll("\\s+", "").toUpperCase();
        StringBuilder[] fence = new StringBuilder[rails];
        for (int i = 0; i < rails; i++) fence[i] = new StringBuilder();

        int dir = 1, row = 0;
        for (char c : text.toCharArray()) {
            fence[row].append(c);
            row += dir;
            if (row == 0 || row == rails - 1) dir *= -1;
        }

        StringBuilder result = new StringBuilder();
        for (StringBuilder sb : fence)
            result.append(sb);
        return result.toString();
    }

    public static String railFenceDecrypt(String cipher, int rails) {
        if (rails <= 1) return cipher;
        int len = cipher.length();
        boolean[][] pattern = new boolean[rails][len];
        int dir = 1, row = 0;

        for (int i = 0; i < len; i++) {
            pattern[row][i] = true;
            row += dir;
            if (row == 0 || row == rails - 1) dir *= -1;
        }

        char[][] rail = new char[rails][len];
        int index = 0;
        for (int i = 0; i < rails; i++) {
            for (int j = 0; j < len; j++) {
                if (pattern[i][j] && index < len)
                    rail[i][j] = cipher.charAt(index++);
            }
        }

        StringBuilder result = new StringBuilder();
        dir = 1; row = 0;
        for (int i = 0; i < len; i++) {
            result.append(rail[row][i]);
            row += dir;
            if (row == 0 || row == rails - 1) dir *= -1;
        }

        return result.toString();
    }

    // ---------- MAIN MENU ----------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Classical Encryption Techniques ===");
        System.out.println("1. Vernam Cipher");
        System.out.println("2. Vigenere Cipher");
        System.out.println("3. One-Time Pad");
        System.out.println("4. Caesar Cipher");
        System.out.println("5. Rail Fence Cipher");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.println("1. Encrypt");
        System.out.println("2. Decrypt");
        System.out.print("Enter operation: ");
        int op = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1 -> { // Vernam
                System.out.print("Enter Text: ");
                String text = sc.nextLine();
                System.out.print("Enter Key (same length): ");
                String key = sc.nextLine();
                System.out.println((op == 1 ? "Encrypted: " : "Decrypted: ") +
                        (op == 1 ? vernamEncrypt(text, key) : vernamDecrypt(text, key)));
            }

            case 2 -> { // Vigenere
                System.out.print("Enter Text: ");
                String text = sc.nextLine();
                System.out.print("Enter Key: ");
                String key = sc.nextLine();
                System.out.println((op == 1 ? "Encrypted: " : "Decrypted: ") +
                        (op == 1 ? vigenereEncrypt(text, key) : vigenereDecrypt(text, key)));
            }

            case 3 -> { // One-Time Pad
                System.out.print("Enter Text: ");
                String text = sc.nextLine().toUpperCase();
                String key;
                if (op == 1) {
                    Random rand = new Random();
                    StringBuilder keyBuilder = new StringBuilder();
                    for (int i = 0; i < text.length(); i++)
                        keyBuilder.append((char) ('A' + rand.nextInt(26)));
                    key = keyBuilder.toString();
                    System.out.println("Generated Key: " + key);
                    System.out.println("Encrypted: " + oneTimePadEncrypt(text, key));
                } else {
                    System.out.print("Enter Key: ");
                    key = sc.nextLine().toUpperCase();
                    System.out.println("Decrypted: " + oneTimePadDecrypt(text, key));
                }
            }

            case 4 -> { // Caesar
                System.out.print("Enter Text: ");
                String text = sc.nextLine();
                System.out.print("Enter Key (number): ");
                int key = sc.nextInt();
                System.out.println((op == 1 ? "Encrypted: " : "Decrypted: ") +
                        (op == 1 ? caesarEncrypt(text, key) : caesarDecrypt(text, key)));
            }

            case 5 -> { // Rail Fence
                System.out.print("Enter Text: ");
                String text = sc.nextLine();
                System.out.print("Enter number of rails: ");
                int rails = sc.nextInt();
                System.out.println((op == 1 ? "Encrypted: " : "Decrypted: ") +
                        (op == 1 ? railFenceEncrypt(text, rails) : railFenceDecrypt(text, rails)));
            }

            default -> System.out.println("Invalid choice!");
        }
        sc.close();
    }
}