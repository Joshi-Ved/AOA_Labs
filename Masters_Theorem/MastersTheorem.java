public class MastersTheorem {

    static void analyze(double a, double b, double k, double p) {
        System.out.println("Master's Theorem Analysis");
        System.out.println("-------------------------");
        System.out.println("Recurrence: T(n) = " + (int) a + "T(n/" + (int) b + ") + Theta(n^" + k + " (log n)^" + p + ")");

        double logBA = Math.log(a) / Math.log(b);
        double eps = 1e-9;

        System.out.printf("log_b(a) = log_%d(%d) = %.4f%n", (int) b, (int) a, logBA);

        if (k < logBA - eps) {
            System.out.println("Case 1: f(n) is polynomially smaller than n^(log_b(a))");
            System.out.printf("Final Result: T(n) = Theta(n^%.4f)%n", logBA);
            return;
        }

        if (Math.abs(k - logBA) <= eps) {
            System.out.println("Case 2: f(n) matches n^(log_b(a)) up to log factors");
            if (Math.abs(p + 1.0) <= eps) {
                System.out.printf("Final Result: T(n) = Theta(n^%.2f log log n)%n", k);
            } else {
                System.out.printf("Final Result: T(n) = Theta(n^%.2f (log n)^%.2f)%n", k, p + 1);
            }
            return;
        }

        System.out.println("Case 3: f(n) is polynomially larger than n^(log_b(a))");
        System.out.printf("Final Result: T(n) = Theta(n^%.2f (log n)^%.2f)%n", k, p);
        System.out.println("(Assuming regularity condition holds)");
    }

    public static void main(String[] args) {
        analyze(2, 2, 1, 0);
        System.out.println();
        analyze(2, 2, 2, 0);
    }
}
