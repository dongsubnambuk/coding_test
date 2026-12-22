import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        for (int i = 0; i < T; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int L = Integer.parseInt(st.nextToken());
            String str = st.nextToken();

            char[] arr = str.toCharArray();

            for (int j = 0; j < arr.length; j++) {
                if (j != L - 1) {
                    System.out.print(arr[j]);
                }
            }

            System.out.println();
        }
    }
}