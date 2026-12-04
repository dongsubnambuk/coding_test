import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        StringTokenizer st = new StringTokenizer(str, " ");

        int[] arr = new int[10];

        for(int i = 0; i<arr.length; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int sum = 0;
        double avg =0.0;

        for(int i =1; i<arr.length; i+=2){
            sum+=arr[i];
        }
        for(int i =2; i<arr.length; i+=3){
            avg+=arr[i];
        }
        System.out.println(sum +" " + String.format("%.1f", avg/3));

    }
}