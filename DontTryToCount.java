package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class DontTryToCount {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(reader.readLine());
            st.nextToken();st.nextToken();
            String x = reader.readLine(), s = reader.readLine();
            int count = 0;
            StringBuilder temp = new StringBuilder(x);

            while (temp.length() < s.length()) {
                temp.append(temp);
                count++;
            }

            String str = temp.toString();

            if (str.contains(s)) {
                sb.append(count).append("\n");
            } else if ((str + str).contains(s)) {
                sb.append(count + 1).append("\n");
            } else {
                sb.append(-1).append("\n");
            }
        }
        System.out.println(sb.toString());
    }
}
