package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class EverybodyLikesGoodArrays {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int count = 0, o = 0, e = 0;
            while (st.hasMoreTokens()) {
                int element = Integer.parseInt(st.nextToken());
                if (element % 2 == 0) {
                    ++e;
                    if (o != 0) {
                        count += o - 1;
                        o = 0;
                    }
                } else {
                    ++o;
                    if (e != 0) {
                        count += e - 1;
                        e = 0;
                    }
                }

            }
            if (e != 0) {
                count += e - 1;
            } 
            if (o != 0) {
                count += o - 1;
            }
            sb.append(count).append('\n');
        }
        System.out.println(sb.toString());
    }
}
