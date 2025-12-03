import java.util.Scanner;

public class Main {

    public static class Math {
        public static long gcd(long a, long b) {
            if (a <= 0 || b <= 0) {
                throw new IllegalArgumentException("Numbers must be positive");
            }
            while (b != 0) {
                long temp = b;
                b = a % b;
                a = temp;
            }
            return a;
        }

        public static long lcm(long a, long b) {
            if (a <= 0 || b <= 0) {
                throw new IllegalArgumentException("Numbers must be positive");
            }
            return (a * b) / gcd(a, b);
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter the first positive integer: ");
            long num1 = scanner.nextLong();

            System.out.print("Enter the second positive integer: ");
            long num2 = scanner.nextLong();

            if (num1 <= 0 || num2 <= 0) {
                System.out.println("Error: Both numbers must be positive integers.");
                return;
            }

            long gcdResult = Math.gcd(num1, num2);
            long lcmResult = Math.lcm(num1, num2);

            System.out.println("Greatest Common Divisor of " + num1 + " and " + num2 + ": " + gcdResult);
            System.out.println("Least Common Multiple of " + num1 + " and " + num2 + ": " + lcmResult);

        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter valid integers.");
        } finally {
            scanner.close();
        }

    }
}