import java.math.BigInteger;
import java.util.Scanner;

public class DiffieHellman 
{

    private static void honestExchange(BigInteger p, BigInteger g, BigInteger a, BigInteger b)
    {
        BigInteger A = g.modPow(a, p);
        BigInteger B = g.modPow(b, p);

        BigInteger sAsha = B.modPow(a, p);
        BigInteger sRaj  = A.modPow(b, p);

        System.out.println("=== Honest exchange (no MITM) ===");
        System.out.println("Asha private a = " + a + ", public A = " + A);
        System.out.println("Raj  private b = " + b + ", public B = " + B);
        System.out.println("Asha computed secret = " + sAsha);
        System.out.println("Raj  computed secret = " + sRaj);
        System.out.println("Secrets match: " + sAsha.equals(sRaj));
    }

    private static void mitmExchangeSingleM(BigInteger p, BigInteger g,
                                           BigInteger a, BigInteger b,
                                           BigInteger m) {

        BigInteger A = g.modPow(a, p);
        BigInteger B = g.modPow(b, p);

        BigInteger M = g.modPow(m, p); // same public value sent to both Asha and Raj

        BigInteger sAshaMohan = M.modPow(a, p);      // Asha computes M^a
        BigInteger mohanWithAsha = A.modPow(m, p);  // Mohan computes A^m

        BigInteger sRajMohan = M.modPow(b, p);       // Raj computes M^b
        BigInteger mohanWithRaj = B.modPow(m, p);   // Mohan computes B^m

        System.out.println("=== MITM attack (single Mohan private key m) ===");
        System.out.println("Asha private a = " + a + ", original public A = " + A);
        System.out.println("Raj  private b = " + b + ", original public B = " + B);
        System.out.println();
        System.out.println("Mohan private m = " + m + ", public M (sent to both) = " + M);
        System.out.println();
        System.out.println("Asha computes secret (using M) = " + sAshaMohan);
        System.out.println("Mohan computes shared secret with Asha = " + mohanWithAsha);
        System.out.println("Match (Asha <-> Mohan): " + sAshaMohan.equals(mohanWithAsha));
        System.out.println();
        System.out.println("Raj computes secret (using M) = " + sRajMohan);
        System.out.println("Mohan computes shared secret with Raj = " + mohanWithRaj);
        System.out.println("Match (Raj <-> Mohan): " + sRajMohan.equals(mohanWithRaj));
        System.out.println();
        System.out.println("Conclusion: Mohan can intercept and derive independent-looking secrets");
        System.out.println("for each party while presenting the same public value to both.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter prime p (decimal): ");
        String pStr = sc.nextLine().trim();
        System.out.print("Enter generator g (decimal): ");
        String gStr = sc.nextLine().trim();

        BigInteger p = new BigInteger(pStr);
        BigInteger g = new BigInteger(gStr);

        System.out.println();
        System.out.println("Using p = " + p + ", g = " + g);
        System.out.println();

        System.out.println("Choose mode:");
        System.out.println("1) Honest exchange (no MITM)");
        System.out.println("2) MITM attack (Mohan intercepts with single private key m)");
        System.out.print("Enter choice (1 or 2): ");
        int choice = Integer.parseInt(sc.nextLine().trim());

        if (choice == 1) {
            System.out.print("Enter Asha's private key a (decimal): ");
            BigInteger a = new BigInteger(sc.nextLine().trim());
            System.out.print("Enter Raj's private key b (decimal): ");
            BigInteger b = new BigInteger(sc.nextLine().trim());
            System.out.println();
            honestExchange(p, g, a, b);
        } else if (choice == 2) {
            System.out.print("Enter Asha's private key a (decimal): ");
            BigInteger a = new BigInteger(sc.nextLine().trim());
            System.out.print("Enter Raj's private key b (decimal): ");
            BigInteger b = new BigInteger(sc.nextLine().trim());
            System.out.print("Enter Mohan's private key m (decimal, used with both): ");
            BigInteger m = new BigInteger(sc.nextLine().trim());
            System.out.println();
            mitmExchangeSingleM(p, g, a, b, m);
        } else {
            System.out.println("Invalid choice. Exiting.");
        }

        sc.close();
    }
}
