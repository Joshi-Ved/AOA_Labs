import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TravelingSalesman {
    private static final int INF = 1_000_000_000;

    static class Result {
        final int cost;
        final List<Integer> tour;

        Result(int cost, List<Integer> tour) {
            this.cost = cost;
            this.tour = tour;
        }
    }

    static Result solve(int[][] graph) {
        int n = graph.length;
        int stateCount = 1 << n;
        int[][] dp = new int[stateCount][n];
        int[][] parent = new int[stateCount][n];

        for (int[] row : dp) {
            Arrays.fill(row, INF);
        }
        for (int[] row : parent) {
            Arrays.fill(row, -1);
        }

        dp[1][0] = 0;

        System.out.println("Traveling Salesman Problem Trace");
        System.out.println("--------------------------------");
        System.out.println("Start city: 0");
        System.out.println("Visited-state format: bitmask over cities 0 to " + (n - 1));
        System.out.println();

        for (int mask = 1; mask < stateCount; mask++) {
            if ((mask & 1) == 0) {
                continue;
            }

            System.out.println("Processing state " + formatMask(mask, n));
            printTransitionHeader();

            boolean printedRow = false;
            for (int currentCity = 0; currentCity < n; currentCity++) {
                if ((mask & (1 << currentCity)) == 0 || dp[mask][currentCity] >= INF) {
                    continue;
                }

                for (int nextCity = 0; nextCity < n; nextCity++) {
                    if ((mask & (1 << nextCity)) != 0 || graph[currentCity][nextCity] >= INF) {
                        continue;
                    }

                    printedRow = true;
                    int nextMask = mask | (1 << nextCity);
                    int candidate = dp[mask][currentCity] + graph[currentCity][nextCity];
                    boolean improved = candidate < dp[nextMask][nextCity];
                    String result = improved ? "update" : "keep";

                    printTransitionRow(
                        currentCity,
                        nextCity,
                        dp[mask][currentCity],
                        graph[currentCity][nextCity],
                        candidate,
                        formatMask(nextMask, n),
                        result
                    );

                    if (improved) {
                        dp[nextMask][nextCity] = candidate;
                        parent[nextMask][nextCity] = currentCity;
                    }
                }
            }

            if (!printedRow) {
                printNoTransitionRow();
            }
            printTableDivider(5, 3, 4, 6, 9, 10);
            System.out.println();
        }

        int fullMask = stateCount - 1;
        int bestCost = INF;
        int bestLastCity = -1;

        System.out.println("Closing the tour by returning to city 0");
        printClosingHeader();
        for (int lastCity = 1; lastCity < n; lastCity++) {
            if (dp[fullMask][lastCity] >= INF || graph[lastCity][0] >= INF) {
                continue;
            }

            int candidate = dp[fullMask][lastCity] + graph[lastCity][0];
            printClosingRow(lastCity, dp[fullMask][lastCity], graph[lastCity][0], candidate);

            if (candidate < bestCost) {
                bestCost = candidate;
                bestLastCity = lastCity;
            }
        }
        printTableDivider(5, 4, 4, 7);

        List<Integer> tour = new ArrayList<>();
        if (bestLastCity == -1) {
            return new Result(INF, tour);
        }

        List<Integer> reversedPath = new ArrayList<>();
        int mask = fullMask;
        int city = bestLastCity;

        reversedPath.add(city);
        while (city != 0) {
            int previous = parent[mask][city];
            mask ^= (1 << city);
            city = previous;
            reversedPath.add(city);
        }

        for (int i = reversedPath.size() - 1; i >= 0; i--) {
            tour.add(reversedPath.get(i));
        }
        tour.add(0);

        System.out.println();
        printTourTable(tour);

        return new Result(bestCost, tour);
    }

    static void printTransitionHeader() {
        printTableDivider(5, 3, 4, 6, 9, 10);
        System.out.printf("| %-5s | %-3s | %-4s | %-6s | %-9s | %-10s |%n", "From", "To", "Cost", "Cand.", "Next Mask", "Result");
        printTableDivider(5, 3, 4, 6, 9, 10);
    }

    static void printTransitionRow(int from, int to, int baseCost, int edgeCost, int candidate, String nextMask, String result) {
        System.out.printf(
            "| %-5d | %-3d | %-4d | %-6d | %-9s | %-10s |%n",
            from,
            to,
            baseCost + edgeCost,
            candidate,
            nextMask,
            result
        );
    }

    static void printNoTransitionRow() {
        System.out.printf("| %-5s | %-3s | %-4s | %-6s | %-9s | %-10s |%n", "-", "-", "-", "-", "-", "no moves");
    }

    static void printClosingHeader() {
        printTableDivider(5, 4, 4, 7);
        System.out.printf("| %-5s | %-4s | %-4s | %-7s |%n", "Last", "Back", "Cost", "Total");
        printTableDivider(5, 4, 4, 7);
    }

    static void printClosingRow(int lastCity, int pathCost, int backCost, int totalCost) {
        System.out.printf("| %-5d | %-4d | %-4d | %-7d |%n", lastCity, backCost, pathCost, totalCost);
    }

    static void printTourTable(List<Integer> tour) {
        System.out.println("Reconstructed optimal tour");
        printTableDivider(5, 5);
        System.out.printf("| %-5s | %-5s |%n", "Step", "City");
        printTableDivider(5, 5);
        for (int i = 0; i < tour.size(); i++) {
            System.out.printf("| %-5d | %-5d |%n", i, tour.get(i));
        }
        printTableDivider(5, 5);
    }

    static void printTableDivider(int... widths) {
        StringBuilder sb = new StringBuilder();
        sb.append('+');
        for (int width : widths) {
            for (int i = 0; i < width + 2; i++) {
                sb.append('-');
            }
            sb.append('+');
        }
        System.out.println(sb);
    }

    static String formatMask(int mask, int width) {
        String binary = Integer.toBinaryString(mask);
        if (binary.length() >= width) {
            return binary;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = binary.length(); i < width; i++) {
            sb.append('0');
        }
        sb.append(binary);
        return sb.toString();
    }

    static String formatTour(List<Integer> tour) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tour.size(); i++) {
            sb.append(tour.get(i));
            if (i < tour.size() - 1) {
                sb.append(" -> ");
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        int[][] graph = {
            {INF, 10, 15, 20},
            {10, INF, 35, 25},
            {15, 35, INF, 30},
            {20, 25, 30, INF}
        };

        Result result = solve(graph);

        if (result.cost >= INF) {
            System.out.println("No Hamiltonian cycle exists for the given graph.");
            return;
        }

        System.out.println();
        System.out.println("Tour order: " + formatTour(result.tour));
        System.out.println("Minimum tour cost: " + result.cost);
    }
}