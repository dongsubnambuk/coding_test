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

        for(int i=0; st.hasMoreTokens(); i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        for(int i =2; i<arr.length; i++){
            arr[i] = arr[i-1] + arr[i-2];

            if(arr[i]>=10){
                arr[i] = arr[i]%10;
            }
        }

        for(int j : arr){
            System.out.print(j + " ");
        }
    }
}