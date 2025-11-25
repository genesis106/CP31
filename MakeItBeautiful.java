package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class MakeItBeautiful {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            boolean allSame = true;
            int number = -1, min = Integer.MAX_VALUE;
            PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
            while (st.hasMoreTokens()) {
                int num = Integer.parseInt(st.nextToken());
                if (number == -1) {
                    number = num;
                } else if (number != num) {
                    allSame = false;
                }
                min = Math.min(num, min);
                pq.add(num);
            }
            if (allSame) {
                sb.append("NO").append('\n');
            } else {
                sb.append("YES").append('\n');
                while (pq.size() > 1) {
                    sb.append(pq.poll() + " ");
                    if (min != -1) {
                        sb.append(min + " ");
                        min = -1;
                    }
                }
                sb.append('\n');
            }

        }
        System.out.println(sb.toString());
    }
}
