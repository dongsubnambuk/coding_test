import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        int[] cnt = new int[b];

        while (a > 1) {
            cnt[a % b]++;
            a = a / b;
        }

        int sum = 0;

        for (int i = 0; i < cnt.length; i++) {
            sum += cnt[i] * cnt[i];
        }

        System.out.println(sum);
    }
}