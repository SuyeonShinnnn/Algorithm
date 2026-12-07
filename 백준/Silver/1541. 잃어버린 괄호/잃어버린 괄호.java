import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] input = br.readLine().split("-");

        List<Integer> list = new ArrayList<>();
        for (String i : input) {
            String[] nums = i.split("\\+");

            int sum = 0;
            for (String n : nums) {
                sum += Integer.parseInt(n);
            }
            list.add(sum);
        }

        int sum = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            sum -= list.get(i);
        }
        System.out.println(sum);
    }
}