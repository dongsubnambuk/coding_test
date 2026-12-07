import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        List<Integer> list = new ArrayList<>();
        int sum = 0;
        int cnt = 0;

        while(true){
            sum += n;
            list.add(sum);

            if(sum % 5 == 0){
                cnt++;
            }

            if(cnt == 2){
                break;
            }
        }

        for(int i = 0; i < list.size(); i++){
            System.out.print(list.get(i) + " ");
        }
    }
}