import java.util.Scanner;

public class Candies_and_Two_Sisters_1335A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int a = n / 2;
            int num = n - a - 1;
            System.out.println(num);
        }
        sc.close();
    }
}
