package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class CoverInWater {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            String sequence = reader.readLine();
            int ans = 0, local = 0;
            for (int j = 0; j < n; j++) {
                char ch = sequence.charAt(j);
                if (ch == '.') {
                    ++local;
                } else {
                    ans += local;
                    local = 0;
                }
                if (local == 3) {
                    ans = 2;
                    local = 0;
                    break;
                }
            }
            sb.append(ans+local).append('\n');
        }
        System.out.println(sb.toString());
    }
}
