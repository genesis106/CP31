package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Desorting {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            long minDiff = Long.MAX_VALUE, prev = Long.parseLong(st.nextToken());
            boolean desorted = false;
            while (st.hasMoreTokens()) {
                long num = Long.parseLong(st.nextToken()), diff = num - prev;
                if (diff < 0) {
                    desorted = true;
                    break;
                }
                minDiff = Math.min(minDiff, diff);
                prev=num;
            }
            if (desorted) {
                sb.append(0).append('\n');
            } else {
                sb.append(minDiff == 0 ? 1 : (minDiff/2)+1).append('\n');
            }
        }
        System.out.println(sb.toString());
    }
}
