package psudo.com;

import java.util.Arrays;

public class PreviousNextPrime {
    public static void main(String[] args) {
        int a[] = {1, 2, 7, 11, 15, 9};
        for (int num : a) {
            System.out.println("Number: " + num);

            // Previous prime
            int prev = num - 1;
            while (prev > 1 && !isPrime(prev)) {
                prev--;
            }
            if (prev > 1) {
                System.out.println("Previous prime: " + prev);
            } else {
                System.out.println("No previous prime");
            }                                                                                                                                                                                                                          

            // Next prime
            int next = num + 1;
            while (!isPrime(next)) {
                next++;
            }
            System.out.println("Next prime: " + next);
            System.out.println();
        }
    }

    static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
