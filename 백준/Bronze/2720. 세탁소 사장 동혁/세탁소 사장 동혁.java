import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());
        int[] coins = {25, 10, 5, 1};

        for (int i = 0; i < T; i++) {
            int C = Integer.parseInt(br.readLine());

            for (int j = 0; j < coins.length; j++) {
                System.out.print(C / coins[j] + " ");
                C = C % coins[j];
            }

            System.out.println();
        }
    }
}