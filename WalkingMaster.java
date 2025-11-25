package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class WalkingMaster {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(st.nextToken()), b = Integer.parseInt(st.nextToken()),
                    c = Integer.parseInt(st.nextToken()), d = Integer.parseInt(st.nextToken());
            int dy = d - b, count = dy;
            if (dy < 0) {
                count = -1;
            } else {
                int dx = c - (a + dy);
                if (dx > 0) {
                    count = -1;
                } else {
                    count += Math.abs(dx);
                }
            }
            sb.append(count).append('\n');
        }
        System.out.println(sb.toString());
    }
}
