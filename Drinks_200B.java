import java.util.Scanner;

public class Drinks_200B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double sum = 0;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            sum += x;
        }
        System.out.println(sum / n);
        sc.close();
    }
}
