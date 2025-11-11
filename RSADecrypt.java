import java.util.Scanner;

public class RSADecrypt {

    static long modPow(long base, long exp, long mod) 
    {
        long result = 1;
        base = base % mod;
        while (exp > 0) {
            if ((exp & 1) == 1)
                result = (result * base) % mod;
            exp = exp >> 1;
            base = (base * base) % mod;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== RSA Decryption ===");
        System.out.print("Enter cipher: ");
        long cipher = sc.nextLong();

        System.out.print("Enter private key d: ");
        long d = sc.nextLong();

        System.out.print("Enter modulus n: ");
        long n = sc.nextLong();

        long decrypted = modPow(cipher, d, n);
        System.out.println("\nDecrypted Message: " + decrypted);

        sc.close();
    }
}
