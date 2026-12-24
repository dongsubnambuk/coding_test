import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int sum = 0;
        int result = 0;

        for (int i = 0; i < 10; i++) {
            int num = Integer.parseInt(br.readLine());

            sum += num;

            if (Math.abs(100 - sum) <= Math.abs(100 - result)) {
                result = sum;
            }
        }

        System.out.println(result);
    }
}