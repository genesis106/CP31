package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class GrasshopperOnALine {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int x = Integer.parseInt(st.nextToken()), k = Integer.parseInt(st.nextToken());
            if (x < k) {
                sb.append(1).append('\n').append(x).append('\n');
            } else {
                int moves = 0;
                int left = 1, right = x;
                StringBuilder temp = new StringBuilder();
                while (x != 0) {
                    if (right % k != 0 && x >= right) {
                        x -= right;
                        ++moves;
                        temp.append(right + " ");
                    } else if (x >= left && left % k != 0) {
                        x -= left;
                        ++moves;
                        temp.append(left + " ");
                    }
                    --right;
                    ++left;
                }
                sb.append(moves).append('\n').append(temp).append('\n');
            }

        }
        System.out.println(sb.toString());
    }
}
