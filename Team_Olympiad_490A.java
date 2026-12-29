import java.util.ArrayList;
import java.util.Scanner;

public class Team_Olympiad_490A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Integer> prog = new ArrayList<>();
        ArrayList<Integer> math = new ArrayList<>();
        ArrayList<Integer> pe = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            int t = sc.nextInt();
            if (t == 1) {
                prog.add(i);
            } else if (t == 2) {
                math.add(i);
            } else {
                pe.add(i);
            }
        }

        int w = Math.min(prog.size(), Math.min(math.size(), pe.size()));
        System.out.println(w);

        for (int i = 0; i < w; i++) {
            System.out.println(prog.get(i) + " " + math.get(i) + " " + pe.get(i));
        }

        sc.close();
    }
}