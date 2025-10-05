
import java.util.*;

public class RemovePrime {

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        int sqrt = (int) Math.sqrt(n);
        for (int div = 3; div <= sqrt; div += 2) {
            if (n % div == 0) {
                return false;
            }
        }
        return true;
    }

    // Remove primes from the list (clean Java 8+ approach)
    public static void solution(ArrayList<Integer> al) {
        al.removeIf(RemovePrime::isPrime);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        try {
            System.out.print("Enter the number of integers you want to input: ");
            int n = scn.nextInt();
            if (n <= 0) {
                System.out.println("No integers to process.");
                return;
            }

            ArrayList<Integer> al = new ArrayList<>();
            System.out.println("Enter the " + n + " integers:");
            for (int i = 0; i < n; i++) {
                al.add(scn.nextInt());
            }

            solution(al);
            System.out.println("Modified list (without primes): " + al);
        } finally {
            scn.close();
        }
    }
}
