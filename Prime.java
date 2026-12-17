import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println("No");
            sc.close();
            return;
        }

        boolean isPrime = true; // native boolean
        for (int i = 2; i <= n / i; i++) { // avoids overflow: i*i <= n
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println(isPrime ? "Yes" : "No");
        sc.close();
    }
}
