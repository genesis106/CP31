package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class ServalandMochaArray {
    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int[] a = new int[n];
            for (int j = 0; j < n; j++) {
                a[j] = Integer.parseInt(st.nextToken());
            }

            boolean possible = false;
            for (int j = 0; j < n && !possible; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (gcd(a[j], a[k]) <= 2) {
                        possible = true;
                        break;
                    }
                }
            }
            sb.append(possible ? "YES" : "NO").append('\n');

        }
        System.out.println(sb.toString());
    }
}
