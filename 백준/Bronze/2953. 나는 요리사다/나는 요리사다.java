import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int[][] arr = new int[5][4];
        int[] sum = new int[5];

        for(int i = 0; i < 5; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            for(int j = 0; j < 4; j++){
                arr[i][j] = Integer.parseInt(st.nextToken());
                sum[i] +=arr[i][j];
            }
        }

        int max = sum[0];
        int maxIndex = 0;



        for(int i =0; i<sum.length; i++){
            if(sum[i]>max){
                max = sum[i];
                maxIndex = i;
            }
        }
        System.out.println(maxIndex+1 + " " + max);
    }
}