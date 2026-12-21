import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int r;

        if (a < b) {
            r = a;
            a = b;
            b = r;
        }

        while (true) {
            r = a % b;
            if (r == 0) {
                break;
            }
                a = b;
                b = r;
            }

            System.out.println(b);
        }
    }
