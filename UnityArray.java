package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class UnityArray {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int m = 0;
            while (st.hasMoreTokens()) {
                if (Integer.parseInt(st.nextToken()) == -1) {
                    ++m;
                }
            }
            int moves = 0;
            if (m % 2 != 0) {
                ++moves;
                --m;
            }
            if (m > n / 2) {
                int sub=m - (n / 2);
                moves += sub;
                m-=sub;
            }
            if(m%2==1){
                ++moves;
            }

            sb.append(moves).append('\n');
        }
        System.out.println(sb.toString());
    }
}
