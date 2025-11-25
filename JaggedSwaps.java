package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class JaggedSwaps {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            boolean flag = true;
            int firstValue = Integer.parseInt(st.nextToken()), min = firstValue;
            while (st.hasMoreTokens()) {
                min = Math.min(min, Integer.parseInt(st.nextToken()));
            }
            if (min != firstValue) {
                flag = false;
            }
            if (flag) {
                sb.append("YES").append('\n');
            } else {
                sb.append("NO").append('\n');
            }
        }
        System.out.println(sb.toString());
    }
}
