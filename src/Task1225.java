package timus;
import java.util.Scanner;

public class Task1225 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        if (N == 1) {
            System.out.println(3);
            return;
        }

        long[] dp = new long[N + 1];
        dp[1] = 3; // B, C, K
        dp[2] = 6; // BC, BK, CB, CK, KB, KC

        for (int i = 3; i <= N; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
            dp[i] *= 2;
        }

        System.out.println(dp[N]);
    }
}