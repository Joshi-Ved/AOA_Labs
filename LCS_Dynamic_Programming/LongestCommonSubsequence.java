public class LongestCommonSubsequence {

    static int[][] buildDpTable(String first, String second) {
        int m = first.length();
        int n = second.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (first.charAt(i - 1) == second.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp;
    }

    static String reconstructLcs(String first, String second, int[][] dp) {
        int i = first.length();
        int j = second.length();
        StringBuilder reversed = new StringBuilder();

        while (i > 0 && j > 0) {
            if (first.charAt(i - 1) == second.charAt(j - 1)) {
                reversed.append(first.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        return reversed.reverse().toString();
    }

    static void printDpTable(String first, String second, int[][] dp) {
        int m = first.length();
        int n = second.length();

        System.out.println("LCS Dynamic Programming Table");
        System.out.println("-----------------------------");
        System.out.println("String 1: " + first);
        System.out.println("String 2: " + second);
        System.out.println();

        System.out.printf("%5s", " ");
        System.out.printf("%5s", "-");
        for (int j = 0; j < n; j++) {
            System.out.printf("%5c", second.charAt(j));
        }
        System.out.println();

        for (int i = 0; i <= m; i++) {
            char rowLabel = (i == 0) ? '-' : first.charAt(i - 1);
            System.out.printf("%5c", rowLabel);
            for (int j = 0; j <= n; j++) {
                System.out.printf("%5d", dp[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        String first = "AGGTAB";
        String second = "GXTXAYB";

        int[][] dp = buildDpTable(first, second);
        String lcs = reconstructLcs(first, second, dp);

        printDpTable(first, second, dp);

        System.out.println();
        System.out.println("LCS string: " + lcs);
        System.out.println("LCS length: " + lcs.length());
    }
}
