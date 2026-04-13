import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FractionalKnapsack {

    static class Item {
        int value;
        int weight;
        int index;
        double ratio;

        Item(int value, int weight, int index) {
            this.value = value;
            this.weight = weight;
            this.index = index;
            this.ratio = (double) value / weight;
        }
    }

    static double solve(int[] values, int[] weights, int capacity) {
        List<Item> items = new ArrayList<>();
        for (int i = 0; i < values.length; i++) {
            items.add(new Item(values[i], weights[i], i));
        }

        items.sort(Comparator.comparingDouble((Item item) -> item.ratio).reversed());

        double totalValue = 0.0;
        System.out.println("Fractional Knapsack Trace");
        System.out.println("-------------------------");
        System.out.println("Capacity = " + capacity);

        for (Item item : items) {
            if (capacity == 0) {
                break;
            }

            if (item.weight <= capacity) {
                capacity -= item.weight;
                totalValue += item.value;
                System.out.printf(
                    "Take full item %d: value=%d, weight=%d, ratio=%.2f, remaining_capacity=%d%n",
                    item.index,
                    item.value,
                    item.weight,
                    item.ratio,
                    capacity
                );
            } else {
                double fraction = (double) capacity / item.weight;
                double addedValue = item.value * fraction;
                totalValue += addedValue;
                System.out.printf(
                    "Take %.2f of item %d: value_added=%.2f, remaining_capacity=0%n",
                    fraction,
                    item.index,
                    addedValue
                );
                capacity = 0;
            }
        }

        System.out.printf("Final Result: Maximum value = %.2f%n", totalValue);
        return totalValue;
    }

    public static void main(String[] args) {
        int[] values = {60, 100, 120};
        int[] weights = {10, 20, 30};
        int capacity = 50;

        solve(values, weights, capacity);
    }
}
