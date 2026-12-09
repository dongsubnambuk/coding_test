import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        StringTokenizer st = new StringTokenizer(str, " ");

        List<Integer> list = new ArrayList<>();
        int[] cnt = new int[11];

        while (st.hasMoreTokens()) {
            int num = Integer.parseInt(st.nextToken());

            if (num == 0) {
                break;
            }

            list.add(num);
        }

        // 점수대별 학생 수 저장
        for (int i = 0; i < list.size(); i++) {
            cnt[list.get(i) / 10]++;
        }

        // 100점대부터 10점대까지 출력
        for (int i = 10; i >= 1; i--) {
            System.out.println(i * 10 + " - " + cnt[i]);
        }
    }
}