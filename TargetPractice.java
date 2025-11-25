package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TargetPractice {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int result = 0;
            for (int row = 0; row < 10; row++) {
                String st = reader.readLine();
                for (int col = 0; col < 10; col++) {
                    char ch = st.charAt(col);
                    if (ch == 'X') {
                        if (row == 0 || col == 0 || row == 9 || col == 9) {
                            result += 1;
                        } else if (row == 1 || col == 1 || row == 8 || col == 8) {
                            result += 2;
                        } else if (row == 2 || col == 2 || row == 7 || col == 7) {
                            result += 3;
                        }else if(row==3||col==3||row==6||col==6){
                            result+=4;
                        }else{
                            result+=5;
                        }
                    }
                }
            }
            sb.append(result).append('\n');
        }
        System.out.println(sb.toString());

    }
}
