public class RecursionTree {

    static void printRecursionTreeCost(int n, int a, int b) {
        System.out.println("Recursion Tree Analysis");
        System.out.println("-----------------------");
        System.out.println("Recurrence: T(n) = " + a + "T(n/" + b + ") + n");

        int level = 0;
        double subproblems = 1;
        double size = n;
        double totalInternalCost = 0;

        while (size >= 1) {
            double levelCost = subproblems * size;
            totalInternalCost += levelCost;
            System.out.printf(
                "Level %d: nodes=%.0f, subproblem_size=%.2f, work_per_level≈%.2f%n",
                level,
                subproblems,
                size,
                levelCost
            );
            subproblems *= a;
            size /= b;
            level++;
        }

        double leafCost = subproblems;
        System.out.printf("Leaf level: nodes=%.0f, leaf_cost≈%.2f%n", subproblems, leafCost);
        System.out.printf("Estimated total cost≈%.2f%n", totalInternalCost + leafCost);
        System.out.println("Asymptotic result: Theta(n log n) for this example.");
    }

    public static void main(String[] args) {
        printRecursionTreeCost(16, 2, 2);
    }
}
