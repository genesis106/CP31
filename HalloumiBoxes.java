package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class HalloumiBoxes {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(reader.readLine());
            Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            StringTokenizer array = new StringTokenizer(reader.readLine());
            int prev = -1;
            boolean flag = true;
            while (array.hasMoreTokens()) {
                int num = Integer.parseInt(array.nextToken());
                if (num < prev) {
                    if (k < 2) {
                        flag = false;
                        break;
                    }
                }
                prev=num;
            }
            if (flag) {
                ans.append("YES").append('\n');
            } else {
                ans.append("NO").append('\n');

            }
        }
        System.out.println(ans.toString());
    }
}
