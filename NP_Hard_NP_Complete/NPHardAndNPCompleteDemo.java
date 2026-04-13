import java.util.ArrayList;
import java.util.List;

public class NPHardAndNPCompleteDemo {
    private static final int INF = 1_000_000_000;

    static boolean[][] subsetSumDpTable(int[] numbers, int target) {
        int n = numbers.length;
        boolean[][] dp = new boolean[n + 1][target + 1];
        dp[0][0] = true;

        for (int i = 1; i <= n; i++) {
            int value = numbers[i - 1];
            for (int sum = 0; sum <= target; sum++) {
                dp[i][sum] = dp[i - 1][sum] || (sum >= value && dp[i - 1][sum - value]);
            }
        }

        return dp;
    }

    static void printSubsetSumTable(int[] numbers, int target, boolean[][] dp) {
        System.out.println("NP-Complete Example: Subset Sum Decision");
        System.out.println("-----------------------------------------");
        System.out.print("Set: {");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}, target = " + target);
        System.out.println();

        System.out.printf("%10s", "item/sum");
        for (int sum = 0; sum <= target; sum++) {
            System.out.printf("%4d", sum);
        }
        System.out.println();

        for (int i = 0; i <= numbers.length; i++) {
            String rowLabel = (i == 0) ? "none" : String.valueOf(numbers[i - 1]);
            System.out.printf("%10s", rowLabel);
            for (int sum = 0; sum <= target; sum++) {
                System.out.printf("%4s", dp[i][sum] ? "T" : "F");
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("Decision result: subset with sum " + target + " exists = " + (dp[numbers.length][target] ? "YES" : "NO"));
    }

    static List<int[]> permutations(int[] arr) {
        List<int[]> result = new ArrayList<>();
        permute(arr, 0, result);
        return result;
    }

    static void permute(int[] arr, int index, List<int[]> out) {
        if (index == arr.length) {
            int[] copy = new int[arr.length];
            System.arraycopy(arr, 0, copy, 0, arr.length);
            out.add(copy);
            return;
        }

        for (int i = index; i < arr.length; i++) {
            swap(arr, index, i);
            permute(arr, index + 1, out);
            swap(arr, index, i);
        }
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static int tourCost(int[][] graph, int[] order) {
        int cost = 0;
        int current = 0;

        for (int city : order) {
            if (graph[current][city] >= INF) {
                return INF;
            }
            cost += graph[current][city];
            current = city;
        }

        if (graph[current][0] >= INF) {
            return INF;
        }

        return cost + graph[current][0];
    }

    static String formatTour(int[] order) {
        StringBuilder sb = new StringBuilder();
        sb.append(0);
        for (int city : order) {
            sb.append(" -> ").append(city);
        }
        sb.append(" -> 0");
        return sb.toString();
    }

    static void tspDemo(int[][] graph, int decisionBound) {
        System.out.println();
        System.out.println("NP-Hard Example: Traveling Salesman Optimization");
        System.out.println("-----------------------------------------------");

        int n = graph.length;
        int[] cities = new int[n - 1];
        for (int i = 1; i < n; i++) {
            cities[i - 1] = i;
        }

        List<int[]> allTours = permutations(cities);

        int bestCost = INF;
        String bestTour = "";

        System.out.printf("| %-22s | %-6s |%n", "Tour", "Cost");
        System.out.println("+------------------------+--------+");
        for (int[] order : allTours) {
            int cost = tourCost(graph, order);
            String tour = formatTour(order);
            String costText = (cost >= INF) ? "INF" : String.valueOf(cost);
            System.out.printf("| %-22s | %-6s |%n", tour, costText);

            if (cost < bestCost) {
                bestCost = cost;
                bestTour = tour;
            }
        }
        System.out.println("+------------------------+--------+");

        System.out.println();
        System.out.println("Optimization result (NP-Hard): minimum tour cost = " + bestCost);
        System.out.println("Best tour: " + bestTour);
        System.out.println("Decision version (NP-Complete): is there a tour with cost <= " + decisionBound + " ? "
            + (bestCost <= decisionBound ? "YES" : "NO"));
    }

    public static void main(String[] args) {
        int[] numbers = {3, 34, 4, 12, 5, 2};
        int target = 9;

        boolean[][] dp = subsetSumDpTable(numbers, target);
        printSubsetSumTable(numbers, target, dp);

        int[][] graph = {
            {INF, 10, 15, 20},
            {10, INF, 35, 25},
            {15, 35, INF, 30},
            {20, 25, 30, INF}
        };

        tspDemo(graph, 80);

        System.out.println();
        System.out.println("Summary:");
        System.out.println("1. Subset Sum Decision is NP-Complete.");
        System.out.println("2. TSP Optimization is NP-Hard.");
        System.out.println("3. TSP Decision version is NP-Complete.");
    }
}
