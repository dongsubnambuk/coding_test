import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int T = Integer.parseInt(st.nextToken());
        int R = Integer.parseInt(st.nextToken());

        int X = m;
        int exerciseTime = 0;
        int totalTime = 0;

        // 운동 자체가 불가능한 경우
        if (m + T > M) {
            System.out.println(-1);
            return;
        }

        while (exerciseTime < N) {
            if (X + T <= M) {
                // 운동
                X += T;
                exerciseTime++;
            } else {
                // 휴식
                X -= R;

                if (X < m) {
                    X = m;
                }
            }

            totalTime++;
        }

        System.out.println(totalTime);
    }
}