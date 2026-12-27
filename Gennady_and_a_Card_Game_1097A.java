import java.util.Scanner;

public class Gennady_and_a_Card_Game_1097A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String p[] = new String[5];

        for (int i = 0; i < 5; i++) {
            p[i] = sc.next();
        }

        boolean flag = false;
        for (int i = 0; i < 5; i++) {
            if (s.charAt(0) == p[i].charAt(0) || s.charAt(1) == p[i].charAt(1)) {
                flag = true;
                break;
            }
        }

        if (flag) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        sc.close();
    }
}
