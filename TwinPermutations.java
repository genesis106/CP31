package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class TwinPermutations {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            boolean flag = true;
            int sum = n;
            for (int j = 1; j <= n; j++) {
                int current = Integer.parseInt(st.nextToken());
                if (flag) {
                    if (current == j) {
                        sb.append(j + " ");
                    } else {
                        flag = false;
                        sum += j;
                    }
                }
                if (!flag) {
                    sb.append(sum - current + " ");
                }
            }
            sb.append('\n');
        }
        System.out.println(sb.toString());
    }
}
