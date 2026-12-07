import java.io.IOException;
import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args)throws IOException {
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        List<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(Integer.parseInt(st.nextToken()));

        int i = 2;
        while(true){
            list.add(list.get(i-1)+list.get(i-2));

            if(list.get(i-1)+list.get(i-2)>100){
                break;
            }
            i++;
        }
        for(int j : list){
            System.out.print(j + " ");
        }
    }
}