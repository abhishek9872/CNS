import java.util.*;

public class CustomEncryption {

    // ---------- ENCRYPTION ----------
    public static String Encrypt(String txt, int key, int primeNum) {
        txt = txt.toUpperCase();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < txt.length(); i++) {
            if (Character.isLetter(txt.charAt(i))) {
                int c = txt.charAt(i) - 'A';
                int val = ((c + key) ^ primeNum) % 26;
                sb.append((char) (val + 'A'));
            } else {
                sb.append(txt.charAt(i)); // keep non-letters
            }
        }
        return sb.toString();
    }

    // ---------- DECRYPTION ----------
    public static String Decrypt(String cipher, int key, int primeNum) {
        cipher = cipher.toUpperCase();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < cipher.length(); i++) {
            if (Character.isLetter(cipher.charAt(i))) {
                int c = cipher.charAt(i) - 'A';
                // Reverse XOR first, then subtract key
                int val = (c ^ primeNum) - key;

                while (val < 0)
                    val += 26;


                sb.append((char) (val + 'A'));
            } else {
                sb.append(cipher.charAt(i));
            }
        }
        return sb.toString();
    }

    // ---------- MAIN ----------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the text: ");
        String text = sc.nextLine().toUpperCase();

        System.out.print("Enter the Key: ");
        int key = sc.nextInt();

        System.out.print("Enter the Prime Number: ");
        int primeNum = sc.nextInt();

        String encrypted = Encrypt(text, key, primeNum);
        System.out.println("Encrypted: " + encrypted);

        String decrypted = Decrypt(encrypted, key, primeNum);
        System.out.println("Decrypted: " + decrypted);

        sc.close();
    }
}
