import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int[] now = new int[4];

        for(int i =0; i<4; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int out = Integer.parseInt(st.nextToken());
            int in = Integer.parseInt(st.nextToken());

            if(i==0){
                now[0] = in;
                continue;
            }
            now[i] = now[i-1] + in - out;
        }

        System.out.println(Arrays.stream(now).max().orElseThrow());

    }
}