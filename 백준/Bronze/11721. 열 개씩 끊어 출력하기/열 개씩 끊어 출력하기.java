import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String str = br.readLine();
        char[] arr = str.toCharArray();

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);

            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }
    }
}