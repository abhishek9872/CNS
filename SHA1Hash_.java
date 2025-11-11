import java.security.MessageDigest;
import java.util.Scanner;

public class SHA1Hash_ {

    // Returns the SHA-1 hash of a given input string in uppercase hexadecimal format
    public static String hash(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] hash = md.digest(input.getBytes());

            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString().toUpperCase(); // Uppercase hex
        } catch (Exception e) {
            throw new RuntimeException("SHA-1 hashing error: " + e.getMessage(), e);
        }
    }

    // ---------- MAIN METHOD ----------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text to hash using SHA-1: ");
        String input = sc.nextLine();
        sc.close();

        String hashed = hash(input);
        System.out.println("SHA-1 Hash: " + hashed);
    }
}
