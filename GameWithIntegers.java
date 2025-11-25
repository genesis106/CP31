package CP31.CP31_800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class GameWithIntegers {
    public static void main(String[] args) throws IOException{
        BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
        int t=Integer.parseInt(reader.readLine());
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<t;i++){
            int n=Integer.parseInt(reader.readLine());
            if(n%3==0){
                sb.append("Second").append('\n');
            }else{
                sb.append("First").append('\n');
            }
        }
        System.out.println(sb.toString());
    }
}
