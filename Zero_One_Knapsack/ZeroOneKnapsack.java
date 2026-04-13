import java.util.ArrayList;
import java.util.List;

public class ZeroOneKnapsack {

    static int solve(int[] values, int[] weights, int capacity) {
        int n = values.length;
        int[][] dp = new int[n + 1][capacity + 1];

        System.out.println("0/1 Knapsack Trace");
        System.out.println("------------------");
        System.out.println("Capacity = " + capacity);

        for (int i = 1; i <= n; i++) {
            int value = values[i - 1];
            int weight = weights[i - 1];

            for (int w = 0; w <= capacity; w++) {
                if (weight <= w) {
                    int includeValue = value + dp[i - 1][w - weight];
                    int excludeValue = dp[i - 1][w];
                    dp[i][w] = Math.max(includeValue, excludeValue);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }

            System.out.print("After item " + (i - 1) + " (value=" + value + ", weight=" + weight + "): [");
            for (int w = 0; w <= capacity; w++) {
                System.out.print(dp[i][w]);
                if (w < capacity) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }

        List<Integer> selectedItems = new ArrayList<>();
        int w = capacity;
        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                selectedItems.add(0, i - 1);
                w -= weights[i - 1];
            }
        }

        System.out.println("Selected item indices: " + selectedItems);
        System.out.println("Final Result: Maximum value = " + dp[n][capacity]);

        return dp[n][capacity];
    }

    public static void main(String[] args) {
        int[] values = {60, 100, 120};
        int[] weights = {10, 20, 30};
        int capacity = 50;

        solve(values, weights, capacity);
    }
}
