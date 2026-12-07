import java.io.IOException;
import java.io.InputStreamReader;
import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args)throws IOException {
        // Please write your code here.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        StringTokenizer st = new StringTokenizer(str," ");

        int[] arr = new int[10];

        for(int i =0; i<arr.length; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int sumOdd = 0;
        for(int i =0; i<arr.length; i+=2){
            sumOdd+=arr[i];
        }

        int sumEven = 0;
        for(int i =1; i<arr.length; i+=2){
            sumEven+=arr[i];
        }

        int max = Math.max(sumOdd,sumEven);
        int min = Math.min(sumOdd,sumEven);

        System.out.println(max-min);

        
    }
}