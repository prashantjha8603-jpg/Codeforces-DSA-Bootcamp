import java.util.Scanner;

public class I_love_username_155A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int max = 0;
        int min = 0;
        int count = 0;
        for (int i = 0; i < n; i++) {

            int score = sc.nextInt();
            if (i == 0) {
                min = max = score;
            } else if (min > score) {
                min = score;
                count++;
            } else if (max < score) {
                max = score;
                count++;
            }
        }
        System.out.println(count);
        sc.close();
    }
}
