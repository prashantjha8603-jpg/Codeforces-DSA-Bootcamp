import java.util.Scanner;

public class LLPS_202A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char ch = 'a';
        int c = 0;
        for (int i = 0; i < s.length(); i++) {
            char ph = s.charAt(i);
            if (ph == ch) {
                c++;
            }
            if (ch < ph) {
                ch = ph;
                c = 1;
            }
        }
        for (int i = 0; i < c; i++) {
            System.out.print(ch);
        }
        System.out.println();

        sc.close();
    }
}
