import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {
    static int n;
    static int m;
    static int[][] map;
    static List<int[]> chicken;
    static List<int[]> house;
    static int min;

    public static void dfs(int depth, int idx, boolean[] selected) {
        if (depth == m) {
            int total = 0;
            for (int i = 0; i < house.size(); i++) {
                int minDist = Integer.MAX_VALUE;

                for (int j = 0; j < chicken.size(); j++) {
                    if (selected[j]) {
                        int[] c = chicken.get(j);
                        int[] h = house.get(i);
                        int d = Math.abs(c[0] - h[0]) + Math.abs(c[1] - h[1]);
                        minDist = Math.min(minDist, d);
                    }
                }
                total += minDist;
                if (total > min) return;
            }
            min = Math.min(min, total);
            return;
        }

        for (int i = idx; i < chicken.size(); i++) {
            selected[i] = true;

            dfs(depth + 1, i + 1, selected);

            selected[i] = false;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] input = br.readLine().split(" ");

        n = Integer.parseInt(input[0]);
        m = Integer.parseInt(input[1]);
        map = new int[n][n];

        chicken = new ArrayList<>();
        house = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            input = br.readLine().split(" ");

            for (int j = 0; j < n; j++) {
                map[i][j] = Integer.parseInt(input[j]);

                if (map[i][j] == 1) {
                    house.add(new int[]{i, j});
                } else if (map[i][j] == 2) {
                    chicken.add(new int[]{i, j});
                }
            }
        }

        min = Integer.MAX_VALUE;

        dfs(0, 0, new boolean[chicken.size()]);
        System.out.println(min);
    }
}