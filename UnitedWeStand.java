package CP31.CP31_800;

import java.io.*;
import java.util.*;

public class UnitedWeStand {

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            StringTokenizer array = new StringTokenizer(reader.readLine());
            int smallest = Integer.parseInt(array.nextToken());
            StringBuilder temp = new StringBuilder();
            StringBuilder small = new StringBuilder();
            int count = 1;
            small.append(smallest).append(" ");
            while (array.hasMoreTokens()) {
                int num = Integer.parseInt(array.nextToken());
                if (num > smallest) {
                    temp.append(num).append(" ");
                } else if (num == smallest) {
                    small.append(smallest).append(" ");
                    ++count;
                } else {
                    temp.append(small);
                    small = new StringBuilder();
                    small.append(num).append(" ");
                    smallest = num;
                    count = 1;
                }
            }
            if (temp.length() == 0) {
                sb.append(-1).append('\n');
            } else {
                sb.append(count).append(" ").append(n-count).append('\n').append(small).append('\n').append(temp).append('\n');
            }
        }
        System.out.println(sb.toString());
    }

}
