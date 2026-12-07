import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args)throws IOException {
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        int[] arr = new int[10];

        for(int i =0; st.hasMoreTokens(); i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        for(int i = 2; i<arr.length; i++){
            arr[i] = arr[i-1] + 2*arr[i-2];
        }

        for(int i : arr){
            System.out.print(i + " ");
        }
    }
}