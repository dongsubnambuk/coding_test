import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        int N = Integer.parseInt(st.nextToken());
        int[] arr = new int[N];

        st = new StringTokenizer(br.readLine());

        for(int i =0; i<N; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int max =arr[0];
        int cnt = 0;

        for(int i =0; i<arr.length; i++){
            if(arr[i]<max){
                max = arr[i];
            }
        }

        for(int i = 0; i<arr.length; i++){
            if(arr[i] == max){
                cnt++;
            }
        }
        System.out.print(max + " " + cnt);
    }
}