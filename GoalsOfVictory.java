package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class GoalsOfVictory {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            reader.readLine();
            int ans = 0;
            StringTokenizer st = new StringTokenizer(reader.readLine());
            while (st.hasMoreTokens()) {
                ans += Integer.parseInt(st.nextToken());
            }
            sb.append(ans*-1).append('\n');
        }
        System.out.println(sb.toString());
    }
}
