import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        int[] arr = new int[10];
        int[] cnt = new int[10];

        for(int i = 0; i < 10; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        for(int i = 0; i < 10; i++){
            cnt[arr[i]]++;
        }

        for(int i = 1; i <= 6; i++){
            System.out.println(i +" "+ "-" + " " +cnt[i]);
        }
    }
}