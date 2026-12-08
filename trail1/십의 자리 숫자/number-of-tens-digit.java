import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        int[] arr = new int[100];
        int[] cnt = new int[10];

        for(int i = 0; st.hasMoreTokens(); i++){
            int num = Integer.parseInt(st.nextToken());

            if(num == 0){
                break;
            }

            arr[i] = num;
        }

        // 십의 자리 숫자 추출
        for(int i = 0; i < arr.length; i++){
            arr[i] = arr[i] / 10;
        }

        // 숫자별 등장 횟수 계산
        for(int i = 0; i < arr.length; i++){
            cnt[arr[i]]++;
        }

        // 결과 출력
        for(int i = 1; i < 10; i++){
            System.out.println(i + " - " + cnt[i]);
        }
    }
}