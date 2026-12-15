import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        List<Integer> list = new ArrayList<>();

        while (st.hasMoreTokens()) {
            int num = Integer.parseInt(st.nextToken());

            if (num == 999 || num == -999) {
                break;
            }

            list.add(num);
        }

        int max =0;
        int min =list.get(0);

        for(int i =0; i<list.size(); i++){
            if(list.get(i)>max){
                max = list.get(i);
            }
            if(list.get(i)<min){
                min = list.get(i);
            }
        }

        System.out.print(max +" " + min);
    }
}