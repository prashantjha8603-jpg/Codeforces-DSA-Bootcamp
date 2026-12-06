import java.util.Scanner;

public class Elephant_617A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int step = x / 5;
        if (x % 5 != 0) {
            step++;
        }
        System.out.println(step);
        sc.close();
    }
}
