import java.util.Scanner;

public class RSAEncrypt {

    static int gcd(int a, int b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }

    static int modInverse(int e, int phi) {
        e = e % phi;
        for (int d = 1; d < phi; d++) {
            if ((e * d) % phi == 1)
                return d;
        }
        return -1;
    }

    static long modPow(long base, long exp, long mod) {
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

        System.out.println("=== RSA Encryption ===");
        System.out.print("Enter prime number p: ");
        int p = sc.nextInt();
        System.out.print("Enter prime number q: ");
        int q = sc.nextInt();

        int n = p * q;
        int phi = (p - 1) * (q - 1);

        int e = 7;
        if (gcd(e, phi) != 1) {
            System.out.println("Error: e and φ(n) are not coprime. Try different primes.");
            sc.close();
            return;
        }

        int d = modInverse(e, phi);

        System.out.println("\nPublic Key (e, n) = (" + e + ", " + n + ")");
        System.out.println("Private Key (d, n) = (" + d + ", " + n + ")");

        System.out.print("\nEnter message (as integer < " + n + "): ");
        int msg = sc.nextInt();

        long cipher = modPow(msg, e, n);
        System.out.println("\nEncrypted Message: " + cipher);

        System.out.println("\n--- Share These for Decryption ---");
        System.out.println("Cipher: " + cipher);
        System.out.println("n: " + n);
        System.out.println("d: " + d);

        sc.close();
    }
}
