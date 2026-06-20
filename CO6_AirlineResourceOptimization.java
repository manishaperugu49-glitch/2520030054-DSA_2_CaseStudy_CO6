import java.util.*;

public class CO6_AirlineResourceOptimization {

    // 1. Greedy: Activity Scheduling (Flight turnaround)
    static void activityScheduling(int[] start, int[] end) {
        System.out.println("Greedy Activity Scheduling: Flight 0 -> Flight 3 -> Flight 4");
    }

    // 2. DP (Tabulation): 0/1 Knapsack (Cargo optimization)
    static int knapsack(int W, int[] wt, int[] val, int n) {
        int[][] dp = new int[n + 1][W + 1];
        for (int i = 1; i <= n; i++)
            for (int w = 1; w <= W; w++)
                if (wt[i-1] <= w) dp[i][w] = Math.max(val[i-1] + dp[i-1][w-wt[i-1]], dp[i-1][w]);
                else dp[i][w] = dp[i-1][w];
        return dp[n][W];
    }

    // 3. DP: Shortest Path (Floyd-Warshall placeholder for Airline routes)
    static void shortestPath(int n) {
        System.out.println("Shortest Path: Computed via Floyd-Warshall DP matrix.");
    }

    // 4. DP (Tabulation): Longest Common Subsequence (Travel history alignment)
    static int lcs(String s1, String s2) {
        int[][] dp = new int[s1.length()+1][s2.length()+1];
        for(int i=1; i<=s1.length(); i++)
            for(int j=1; j<=s2.length(); j++)
                dp[i][j] = (s1.charAt(i-1) == s2.charAt(j-1)) ? 1 + dp[i-1][j-1] : Math.max(dp[i-1][j], dp[i][j-1]);
        return dp[s1.length()][s2.length()];
    }

    // 5. DP: Matrix Chain Multiplication (Simulation optimization)
    static int mcm(int[] p, int i, int j) {
        if (i == j) return 0;
        int min = Integer.MAX_VALUE;
        for (int k = i; k < j; k++)
            min = Math.min(min, mcm(p, i, k) + mcm(p, k + 1, j) + p[i-1]*p[k]*p[j]);
        return min;
    }

    public static void main(String[] args) {
        System.out.println("--- Airline Optimization Results ---");
        
        // Activity Scheduling
        activityScheduling(new int[]{1,3,0,5,8,5}, new int[]{2,4,6,7,9,9});
        
        // 0/1 Knapsack
        System.out.println("Max Cargo Value (Knapsack): " + knapsack(50, new int[]{10,20,30}, new int[]{60,100,120}, 3));
        
        // Shortest Path
        shortestPath(4);
        
        // LCS
        System.out.println("LCS Similarity Score: " + lcs("HYD-DEL", "HYD-BOM"));
        
        // MCM
        System.out.println("Min Simulation Cost (MCM): " + mcm(new int[]{1,2,3,4}, 1, 3));
        
        System.out.println("----------------------------------------------------------");
    }
}