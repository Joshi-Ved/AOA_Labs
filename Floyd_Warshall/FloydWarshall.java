import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FloydWarshall {
    private static final int INF = 1_000_000_000;

    static class Result {
        int[][] dist;
        Integer[][] next;

        Result(int[][] dist, Integer[][] next) {
            this.dist = dist;
            this.next = next;
        }
    }

    static Result floydWarshall(int[][] graph) {
        int n = graph.length;
        int[][] dist = new int[n][n];
        Integer[][] next = new Integer[n][n];

        for (int i = 0; i < n; i++) {
            dist[i] = Arrays.copyOf(graph[i], n);
            for (int j = 0; j < n; j++) {
                if (i != j && graph[i][j] < INF) {
                    next[i][j] = j;
                }
            }
        }

        System.out.println("Floyd-Warshall Trace");
        System.out.println("--------------------");

        for (int k = 0; k < n; k++) {
            System.out.println("Using intermediate vertex " + k);
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] < INF && dist[k][j] < INF && dist[i][k] + dist[k][j] < dist[i][j]) {
                        int old = dist[i][j];
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];
                        System.out.println("  update d[" + i + "][" + j + "] : " + old + " -> " + dist[i][j]);
                    }
                }
            }
        }

        return new Result(dist, next);
    }

    static List<Integer> buildPath(int u, int v, Integer[][] next) {
        if (next[u][v] == null) {
            return new ArrayList<>();
        }

        List<Integer> path = new ArrayList<>();
        path.add(u);

        while (u != v) {
            u = next[u][v];
            path.add(u);
        }

        return path;
    }

    static void printDistanceMatrix(int[][] dist) {
        System.out.println("All-Pairs Shortest Path Matrix");
        for (int[] row : dist) {
            StringBuilder sb = new StringBuilder();
            for (int value : row) {
                String cell = value >= INF ? "INF" : Integer.toString(value);
                sb.append(String.format("%4s", cell));
            }
            System.out.println(sb);
        }
    }

    public static void main(String[] args) {
        int[][] graph = {
            {0, 5, INF, 10},
            {INF, 0, 3, INF},
            {INF, INF, 0, 1},
            {INF, INF, INF, 0}
        };

        Result result = floydWarshall(graph);
        printDistanceMatrix(result.dist);

        System.out.println("Sample paths");
        int[][] pairs = {{0, 3}, {0, 2}, {1, 3}};

        for (int[] pair : pairs) {
            int source = pair[0];
            int target = pair[1];
            List<Integer> path = buildPath(source, target, result.next);
            if (!path.isEmpty()) {
                System.out.println(
                    "Path " + source + " -> " + target + ": " + path + ", cost = " + result.dist[source][target]
                );
            } else {
                System.out.println("No path from " + source + " to " + target);
            }
        }
    }
}
