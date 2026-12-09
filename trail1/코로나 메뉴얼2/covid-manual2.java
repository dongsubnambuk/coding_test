import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] cold = new String[3];
        int[] tmp = new int[3];

        for (int i = 0; i < 3; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            cold[i] = st.nextToken();
            tmp[i] = Integer.parseInt(st.nextToken());
        }

        String[] grade = new String[3];
        int[] cnt = new int[4];
        String check = "";

        for (int i = 0; i < 3; i++) {
            if (cold[i].equals("Y") && tmp[i] >= 37) {
                check = "A";
            } else if (cold[i].equals("N") && tmp[i] >= 37) {
                check = "B";
            } else if (cold[i].equals("Y") && tmp[i] < 37) {
                check = "C";
            } else {
                check = "D";
            }

            grade[i] = check;
        }

        for (int i = 0; i < 3; i++) {
            cnt["ABCD".indexOf(grade[i])]++;
        }

        for (int i = 0; i < cnt.length; i++) {
            System.out.print(cnt[i] + " ");
        }

        if (cnt[0] >= 2) {
            System.out.print("E");
        }
    }
}