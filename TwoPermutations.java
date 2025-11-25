package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class TwoPermutations {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int n = Integer.parseInt(st.nextToken()), a = Integer.parseInt(st.nextToken()),
                    b = Integer.parseInt(st.nextToken());
            boolean flag = true;
            int sum = a + b;
            if (!((a==n&&b==n)||n-sum>=2)) {
                flag = false;
            }
            sb.append(flag ? "YES" : "NO").append('\n');
        }
        System.out.println(sb.toString());
    }
}
