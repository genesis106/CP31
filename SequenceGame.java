package CP31.CP31_800;

import java.io.*;
import java.util.*;

public class SequenceGame {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            StringTokenizer array = new StringTokenizer(reader.readLine());
            if (n == 1) {
                sb.append(1).append('\n').append(array.nextToken()).append('\n');
            } else {
                int count = 1;
                StringBuilder temp = new StringBuilder();
                int prev = Integer.parseInt(array.nextToken());
                temp.append(prev);
                while (array.hasMoreTokens()) {
                    temp.append(" ");
                    int num = Integer.parseInt(array.nextToken());
                    if (prev <= num) {
                        count++;
                        temp.append(num);
                    } else {
                        count += 2;
                        temp.append(1).append(" ").append(num);
                    }
                    prev = num;
                }
                sb.append(count).append('\n').append(temp).append('\n');
            }
        }
        System.out.println(sb.toString());
    }
}
