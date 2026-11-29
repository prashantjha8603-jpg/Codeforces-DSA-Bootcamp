import java.util.*;

public class Two_Arrays_And_Swaps_1353B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int arr[] = new int[n];
            int brr[] = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                brr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            Arrays.sort(brr);
            int a = 0, b = n - 1;
            while (k != 0) {
                if (arr[a] < brr[b]) {
                    int temp = arr[a];
                    arr[a] = brr[b];
                    brr[b] = temp;
                    a++;
                    b--;
                } else {
                    break;
                }
                k--;
            }
            int sum = 0;
            for (int i = 0; i < n; i++) {
                sum += arr[i];
            }
            System.out.println(sum);
        }
        sc.close();
    }
}
