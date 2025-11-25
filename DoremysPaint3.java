package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class DoremysPaint3 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            boolean flag = true;
            if (n > 2) {
                HashMap<Integer, Integer> map = new HashMap<>();

                while (st.hasMoreTokens()) {
                    int num = Integer.parseInt(st.nextToken());
                    map.put(num, map.getOrDefault(num, 0) + 1);
                    if (map.size() == 3) {
                        flag = false;
                        break;
                    }
                }
                if (map.size() == 2) {
                    int v1 = 0, v2 = 0;
                    for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                        if (v1 == 0) {
                            v1 = entry.getValue();
                        } else {
                            v2 = entry.getValue();
                        }
                    }
                    if (Math.abs(v2 - v1) > 1) {
                        flag = false;
                    }
                }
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
