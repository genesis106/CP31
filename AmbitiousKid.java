package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class AmbitiousKid {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        reader.readLine();
        StringTokenizer st = new StringTokenizer(reader.readLine());
        int min = Integer.MAX_VALUE;
        while (st.hasMoreTokens()) {
            min = Math.min(Math.abs(Integer.parseInt(st.nextToken())), min);
        }
        System.out.println(min);
    }
}
