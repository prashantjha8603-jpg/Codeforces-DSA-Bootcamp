import java.util.Scanner;

public class Median_Maximization_1566A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            long s = sc.nextLong();
            long mid;
            mid = n / 2 + 1;
            System.out.println(s / mid);
        }
        sc.close();
    }
}
