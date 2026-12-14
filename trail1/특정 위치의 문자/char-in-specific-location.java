import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) throws IOException  {
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] arr = new String[]{"L","E", "B", "R", "O", "S"};
        String str = br.readLine();

        int idx = -1;

        for(int i =0; i< arr.length; i++){
            if(arr[i].equals(str)){
                idx = i;
            }
        }
        if(idx ==-1){
            System.out.println("None");
        }
        else{
            System.out.println(idx);
        }

    }
}