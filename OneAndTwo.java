package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class OneAndTwo {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            reader.readLine();
            StringTokenizer st = new StringTokenizer(reader.readLine());
            HashMap<Integer, Integer> map = new HashMap<>();
            int iter = 1, total = 0;
            while (st.hasMoreTokens()) {
                int num = Integer.parseInt(st.nextToken());
                if (num == 2) {
                    map.put(++total, iter);
                }
                ++iter;
            }
            if (total % 2 == 1) {
                sb.append(-1).append('\n');
            } else {
                if (total == 0) {
                    sb.append(1).append('\n');
                } else {
                    sb.append(map.get(total / 2)).append('\n');
                }
            }
        }
        System.out.println(sb.toString());
    }
}
