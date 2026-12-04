import java.util.Arrays;
import java.util.Scanner;

public class Gamer_Hemose_1592A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long h = sc.nextLong();
            long h1 = 0;
            long h2 = 0;
            for (int i = 0; i < n; i++) {
                int a = sc.nextInt();
                if (a >= h1) {
                    h2 = h1;
                    h1 = a;
                } else if (a > h2) {
                    h2 = a;
                }
            }
            long pair = h / (h1 + h2);
            long rem = h % (h1 + h2);

            if (rem == 0) {
                pair = 2 * pair;
            } else if (rem <= h1) {
                pair = 2 * pair + 1;
            } else {
                pair = 2 * pair + 2;
            }
            System.out.println(pair);
        }
        sc.close();
    }
}
