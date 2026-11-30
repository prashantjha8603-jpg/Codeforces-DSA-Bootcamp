import java.util.Scanner;

public class New_Year_and_Hurry_750A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int time = 240 - k;
        int timesum = 0;

        int i = 0;
        while (i < n) {

            if (timesum + (i + 1) * 5 <= time) {
                i++;
                timesum += i * 5;
            } else {
                break;
            }
        }
        System.out.println(i);
        sc.close();
    }
}
