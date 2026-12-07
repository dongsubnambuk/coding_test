import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args)throws IOException {
        // Please write your code here.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];

        String str = br.readLine();
        StringTokenizer st = new StringTokenizer(str," ");

        for(int i =0; i<arr.length; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        LinkedList<Integer> list = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.toCollection(LinkedList::new));

        for(int i = 0; i<list.size(); i++){
            if(list.get(i)%2!=0){
                list.remove(i);
                i--;
            }
        }
        for( int j : list){
            System.out.print(j + " ");
        }

    }
}