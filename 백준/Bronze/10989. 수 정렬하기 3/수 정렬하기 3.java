import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int T = Integer.parseInt(br.readLine());

        int[] cnt = new int[10001];

        // 숫자별 등장 횟수 저장
        for (int i = 0; i < T; i++) {
            int num = Integer.parseInt(br.readLine());
            cnt[num]++;
        }

        // 작은 숫자부터 등장 횟수만큼 출력
        for (int i = 1; i < cnt.length; i++) {
            for (int j = 0; j < cnt[i]; j++) {
                bw.write(i + "\n");
            }
        }

        bw.flush();
    }
}