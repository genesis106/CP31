package CP31.CP31_800;
import java.util.*;
import java.io.*;

public class Buttons {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer array = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(array.nextToken()), b = Integer.parseInt(array.nextToken()),
                    c = Integer.parseInt(array.nextToken());
            if (a == b) {
                sb.append(c % 2 == 1 ? "First" : "Second").append('\n');
            }
            else if (a > b) {
                sb.append("First").append('\n');
            } else {
                sb.append("Second").append('\n');
            }

        }
        System.out.println(sb.toString());
    }

}
