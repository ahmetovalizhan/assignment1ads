import java.util.*;

public class Main {

    static void printDigits(int n) {
        if (n == 0) return;
        printDigits(n / 10);
        System.out.println(n % 10);
    }

    static int sum(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sum(arr, n - 1);
    }

    static boolean isPrime(int n, int i) {
        if (n <= 2) return n == 2;
        if (n % i == 0) return false;
        if (i * i > n) return true;
        return isPrime(n, i + 1);
    }

    static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    static int fib(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fib(n - 1) + fib(n - 2);
    }

    static long power(int a, int n) {
        if (n == 0) return 1;
        return a * power(a, n - 1);
    }

    static void reverse(int n, Scanner sc) {
        if (n == 0) return;
        int x = sc.nextInt();
        reverse(n - 1, sc);
        System.out.print(x + " ");
    }

    static boolean digitsOnly(String s, int i) {
        if (i == s.length()) return true;
        if (!Character.isDigit(s.charAt(i))) return false;
        return digitsOnly(s, i + 1);
    }

    static int length(String s, int i) {
        if (i == s.length()) return 0;
        return 1 + length(s, i + 1);
    }

    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {

        printDigits(5481);

        int[] arr = {3,2,4,1};
        System.out.println((double)sum(arr, arr.length)/arr.length);

        System.out.println(isPrime(7,2) ? "Prime" : "Composite");

        System.out.println(factorial(5));

        System.out.println(fib(5));

        System.out.println(power(2,10));

        Scanner sc = new Scanner(System.in);
        // reverse(4, sc);

        System.out.println(digitsOnly("123456",0) ? "Yes" : "No");

        System.out.println(length("hello",0));

        System.out.println(gcd(32,48));
    }
}