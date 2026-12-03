
import java.util.HashMap;
import java.util.Scanner;

public class Electricity {

    // Constant Time O(1)
    public static double calculateSlabBill(int units) {
        double bill = 0.0;
        if (units <= 100) {
            bill = units * 1.5;
        } else if (units <= 200) {
            bill = (100 * 1.5) + ((units - 100) * 2.5);
        } else if (units <= 500) {
            bill = (100 * 1.5) + (100 * 2.5) + ((units - 200) * 4.0);
        } else {
            bill = (100 * 1.5) + (100 * 2.5) + (300 * 4.0) + ((units - 500) * 6.0);
        }
        return bill;
    }

    // Brute-Force Solution - Quadratic Time O(n^2)
    public static int findPeakUsageBruteForce(int[] dailyUnits) {
        int n = dailyUnits.length;
        for (int i = 0; i < n; i++) {
            boolean isMax = true;
            for (int j = 0; j < n; j++) {
                if (dailyUnits[j] > dailyUnits[i]) {
                    isMax = false;
                    // Best Case Early Exit
                    break;
                }
            }
            if (isMax) {
                return dailyUnits[i];
            }
        }
        return -1;
    }

    // Optimized Solution - Linear Time O(n)
    public static int findPeakUsageOptimized(int[] dailyUnits) {
        int maxUnits = dailyUnits[0];
        // Dropping Constants
        for (int i = 1; i < dailyUnits.length; i++) {
            if (dailyUnits[i] > maxUnits) {
                maxUnits = dailyUnits[i];
            }
        }
        return maxUnits;
    }

    // Time-Space Trade-off
    public static int[] findSpikeDays(int[] dailyUnits, int targetCombinedUnits) {
        // Space Complexity O(n)
        HashMap<Integer, Integer> seenUnits = new HashMap<>();
        // Best, Average, and Worst Case Analysis
        for (int i = 0; i < dailyUnits.length; i++) {
            int complement = targetCombinedUnits - dailyUnits[i];
            if (seenUnits.containsKey(complement)) {
                return new int[]{seenUnits.get(complement) + 1, i + 1};
            }
            seenUnits.put(dailyUnits[i], i);
        }
        return new int[]{-1, -1};
    }

    // Electricity Billing System
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days in billing cycle: ");
        int n = sc.nextInt();

        // Estimating Feasibility
        if (n <= 0 || n > 100000) {
            System.out.println("Input out of feasible range (1 to 100,000 days).");
            sc.close();
            return;
        }

        // Input Space Allocation
        int[] dailyUnits = new int[n];
        int totalUnits = 0;

        System.out.println("Enter daily electricity consumption (in kWh):");
        // Growth with Input Size
        for (int i = 0; i < n; i++) {
            dailyUnits[i] = sc.nextInt();
            totalUnits += dailyUnits[i];
        }

        double totalBill = calculateSlabBill(totalUnits);
        int peakDayUnits = findPeakUsageOptimized(dailyUnits);

        System.out.print("Enter target combined spike threshold (kWh) for 2-day alert: ");
        int threshold = sc.nextInt();
        int[] spikeDays = findSpikeDays(dailyUnits, threshold);

        // Asymptotic Notation - Dropping Constants and Lower-Order Terms
        System.out.println("\n--- WattWise Smart Electricity Bill ---");
        System.out.println("Total Units Consumed : " + totalUnits + " kWh");
        System.out.printf("Total Payable Amount : Rs. %.2f\n", totalBill);
        System.out.println("Peak Daily Usage     : " + peakDayUnits + " kWh");

        if (spikeDays[0] != -1) {
            System.out.println("Spike Alert          : Days " + spikeDays[0] + " and " + spikeDays[1] + " combined hit " + threshold + " kWh.");
        } else {
            System.out.println("Spike Alert          : No two days combined reached " + threshold + " kWh.");
        }

        sc.close();
    }
}

