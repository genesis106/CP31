package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class HowMuchDoesDaytonaCost {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(reader.readLine());
            st.nextToken();int k = Integer.parseInt(st.nextToken());
            StringTokenizer array = new StringTokenizer(reader.readLine());
            boolean present = false;
            while (array.hasMoreTokens()) {
                if (k == Integer.parseInt(array.nextToken())) {
                    present = true;
                    break;
                }
            }
            sb.append(present ? "YES" : "NO").append('\n');
        }
        System.out.println(sb.toString());
    }
}
