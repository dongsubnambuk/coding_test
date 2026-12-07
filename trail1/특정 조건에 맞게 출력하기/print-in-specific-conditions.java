import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        List<Integer> list = new ArrayList<>();

        while(st.hasMoreTokens()){
            int num = Integer.parseInt(st.nextToken());

            if(num == 0){
                break;
            }

            list.add(num);
        }


        for(int i = 0; i < list.size(); i++){
            // set(인덱스, 변경할 값)
            if(list.get(i) % 2 != 0){
                list.set(i, list.get(i) + 3);
            }
            else{
                list.set(i, list.get(i) / 2);
            }
        }

        for(int j : list){
            System.out.print(j + " ");
        }
    }
}