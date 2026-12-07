import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        int[] arr = new int[10];
        StringTokenizer st = new StringTokenizer(str," ");

        for(int i =0; i<arr.length; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int num =0;
        for(int i =0; i<arr.length; i++){
            if(arr[i]%3==0){
                num = arr[i-1];
                break;
            }
        }
System.out.println(num);

    }
}