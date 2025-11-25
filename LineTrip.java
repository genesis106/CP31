package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class LineTrip {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb=new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(reader.readLine());
            st.nextToken();int x = Integer.parseInt(st.nextToken());
            int min = Integer.MIN_VALUE;
            StringTokenizer distances = new StringTokenizer(reader.readLine());
            int prev = 0;
            while (distances.hasMoreTokens()) {
                int nextDist = Integer.parseInt(distances.nextToken());
                min = Math.max(min, nextDist - prev);
                prev = nextDist;
            }
            min = Math.max(min, 2*(x - prev));
            sb.append(min).append('\n');
        }
        System.out.println(sb.toString());
    }
}
