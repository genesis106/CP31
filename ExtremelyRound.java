package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ExtremelyRound {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < t; i++) {
            int num = Integer.parseInt(reader.readLine());
            if (num < 10) {
                sb.append(num).append('\n');
            } else {
                int digits = (int) Math.floor(Math.log10(num)); 
                int result=9*digits+(int)(num/Math.pow(10,digits));
                sb.append(result).append('\n');
            }

        }
        System.out.println(sb.toString());
    }
}
