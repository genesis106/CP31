package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BlankSpace {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            reader.readLine();
            StringTokenizer st = new StringTokenizer(reader.readLine());
            long max = Long.MIN_VALUE, local = 0;
            while (st.hasMoreTokens()) {
                int num = Integer.parseInt(st.nextToken());
                if (num == 0) {
                    ++local;
                } else {
                    max = Math.max(max, local);
                    local = 0;
                }
            }
            max = Math.max(max, local);
            sb.append(max).append('\n');
        }
        System.out.println(sb.toString());
    }
}
