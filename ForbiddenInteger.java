package CP31.CP31_800;

import java.io.*;
import java.util.*;

public class ForbiddenInteger {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());

        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken()), k = Integer.parseInt(st.nextToken()),
                    x = Integer.parseInt(st.nextToken());

            if (x != 1) {
                System.out.println("YES");
                System.out.println(n);
                for (int j = 0; j < n; j++) {
                    System.out.print("1 ");
                }
                System.out.println();
            } else {
                if (k == 1) {
                    System.out.println("NO");
                } else if (k == 2) {
                    if (n % 2 == 1) {
                        System.out.println("NO");
                    } else {
                        System.out.println("YES");
                        System.out.println(n / 2);
                        for (int j = 0; j < n / 2; j++) {
                            System.out.print("2 ");
                        }
                        System.out.println();
                    }
                } else {
                    System.out.println("YES");
                    if (n % 2 == 0) {
                        System.out.println(n / 2);
                        for (int j = 0; j < n / 2; j++){
                            System.out.print("2 ");}
                    } else {
                        System.out.println((n - 3) / 2 + 1);
                        System.out.print("3 ");
                        for (int j = 0; j < (n - 3) / 2; j++)
                            System.out.print("2 ");
                    }
                    System.out.println();
                }
            }
        }
    }
}
