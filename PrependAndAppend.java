package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PrependAndAppend {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            String st = reader.readLine();
            int left = 0, right = n - 1;
            while (left < right) {
                int l = st.charAt(left) - '0', r = st.charAt(right) - '0';
                if (l != r) {
                    n -= 2;
                } else {
                    break;
                }
                ++left;
                --right;
            }
            sb.append(n).append('\n');
        }
        System.out.println(sb.toString());
    }
}
