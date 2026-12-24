import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        // 바구니 N개 보유
        // 왼쪽 i번째 ~ j번째까지 M번 교체
        // 가장 왼쪽부터 출력

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] arr = new int[N];
        for(int i =0; i<N; i++){
            arr[i] = i+1;
        }

        for(int i =0; i<M; i++){
            st = new StringTokenizer(br.readLine());
            int left = Integer.parseInt(st.nextToken()) -1;
            int right = Integer.parseInt(st.nextToken()) -1;

            while (left<right){
                int tmp = arr[left];
                arr[left] = arr[right];
                arr[right] = tmp;

                left++;
                right--;
            }
        }
        for(int i : arr){
            System.out.print(i +" ");
        }
    }
}