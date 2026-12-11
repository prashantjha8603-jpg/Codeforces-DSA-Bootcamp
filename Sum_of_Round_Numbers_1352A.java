import java.util.Scanner;
import java.util.ArrayList;

public class Sum_of_Round_Numbers_1352A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int z = 1;
            ArrayList<Integer> ans = new ArrayList<>();
            while (n != 0) {
                int x = n % 10;
                n /= 10;
                if (x != 0) {
                    ans.add(x * z);
                }
                z *= 10;
            }
            System.out.println(ans.size());
            for (int num : ans) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
