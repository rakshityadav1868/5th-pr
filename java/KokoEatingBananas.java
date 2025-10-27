import java.util.*;

/**
 * Koko Eating Bananas Problem Solution
 * 
 * Koko loves to eat bananas. There are n piles of bananas, the i-th pile has piles[i] bananas.
 * The guards have gone and will come back in h hours. Koko can decide her bananas-per-hour 
 * eating speed of k. Each hour, she chooses some pile of bananas and eats k bananas from that 
 * pile. If the pile has less than k bananas, she eats all of them instead and will not eat 
 * any more bananas during this hour.
 * 
 * Return the minimum integer k such that she can eat all the bananas within h hours.
 * 
 * Problem: LeetCode 875 - Koko Eating Bananas
 * 
 * Approach: Binary Search
 * Time Complexity: O(n * log(max(piles))) where n is the number of piles
 * Space Complexity: O(1)
 * 
 * @author Hacktoberfest2025 Contributor
 */
public class KokoEatingBananas {
    
    /**
     * Calculates the minimum eating speed k such that all bananas can be eaten within h hours
     * 
     * @param piles Array of banana piles
     * @param h Number of hours before guards return
     * @return Minimum eating speed k
     */
    public static int minEatingSpeed(int[] piles, int h) {
        // Edge case: if there are no piles
        if (piles == null || piles.length == 0) {
            return 0;
        }
        
        // Find the maximum number of bananas in any pile
        int max = 0;
        for (int pile : piles) {
            max = Math.max(max, pile);
        }
        
        // Binary search for the minimum valid eating speed
        int left = 1;  // Minimum possible speed
        int right = max;  // Maximum possible speed (eat one pile per hour)
        int result = right;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            // Check if mid speed allows eating all bananas within h hours
            if (canEatAllBananas(piles, mid, h)) {
                result = mid;  // Update result and try for a smaller speed
                right = mid - 1;
            } else {
                // Need a higher speed
                left = mid + 1;
            }
        }
        
        return result;
    }
    
    /**
     * Checks if Koko can eat all bananas within h hours at given speed
     * 
     * @param piles Array of banana piles
     * @param speed Eating speed (bananas per hour)
     * @param h Available hours
     * @return true if all bananas can be eaten, false otherwise
     */
    private static boolean canEatAllBananas(int[] piles, int speed, int h) {
        long totalHours = 0;
        
        for (int pile : piles) {
            // Calculate hours needed for this pile
            // Math.ceil(pile / speed) = (pile + speed - 1) / speed (to avoid floating point)
            totalHours += (pile + speed - 1) / speed;
            
            // Early termination if already exceeds h hours
            if (totalHours > h) {
                return false;
            }
        }
        
        return totalHours <= h;
    }
    
    /**
     * Helper method to print the solution with explanation
     * 
     * @param piles Array of banana piles
     * @param h Number of hours
     */
    public static void printSolution(int[] piles, int h) {
        System.out.println("\n=== Koko Eating Bananas Problem ===");
        System.out.println("Piles: " + Arrays.toString(piles));
        System.out.println("Available hours: " + h);
        
        int minSpeed = minEatingSpeed(piles, h);
        
        System.out.println("Minimum eating speed required: " + minSpeed + " bananas/hour");
        System.out.println("\nExplanation:");
        System.out.println("Koko needs to eat at least " + minSpeed + " bananas per hour");
        System.out.println("to finish all bananas within " + h + " hours.");
        
        // Show simulation
        System.out.println("\nSimulation:");
        long totalHours = 0;
        for (int i = 0; i < piles.length; i++) {
            long hoursForPile = (piles[i] + minSpeed - 1) / minSpeed;
            totalHours += hoursForPile;
            System.out.printf("Pile %d (%d bananas) → %d hour(s)\n", 
                            i + 1, piles[i], hoursForPile);
        }
        System.out.println("Total hours: " + totalHours + " (within limit of " + h + ")\n");
    }
    
    /**
     * Main method to demonstrate the solution
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Koko Eating Bananas Problem ===");
        System.out.println("Find the minimum eating speed for Koko!");
        System.out.println("\nEnter the number of test cases or -1 for default examples:");
        
        int testCases = scanner.nextInt();
        
        if (testCases == -1) {
            // Run default test cases
            runDefaultTestCases();
        } else {
            // Run custom test cases
            for (int t = 0; t < testCases; t++) {
                System.out.println("\n--- Test Case " + (t + 1) + " ---");
                System.out.print("Enter number of piles: ");
                int n = scanner.nextInt();
                
                int[] piles = new int[n];
                System.out.println("Enter the banana counts for each pile:");
                for (int i = 0; i < n; i++) {
                    piles[i] = scanner.nextInt();
                }
                
                System.out.print("Enter available hours (h): ");
                int h = scanner.nextInt();
                
                printSolution(piles, h);
            }
        }
        
        scanner.close();
    }
    
    /**
     * Runs default test cases to demonstrate the solution
     */
    private static void runDefaultTestCases() {
        // Test Case 1: Example from LeetCode
        System.out.println("\n--- Test Case 1 ---");
        int[] piles1 = {3, 6, 7, 11};
        int h1 = 8;
        printSolution(piles1, h1);
        
        // Test Case 2: Another example
        System.out.println("\n--- Test Case 2 ---");
        int[] piles2 = {30, 11, 23, 4, 20};
        int h2 = 5;
        printSolution(piles2, h2);
        
        // Test Case 3: One more example
        System.out.println("\n--- Test Case 3 ---");
        int[] piles3 = {30, 11, 23, 4, 20};
        int h3 = 6;
        printSolution(piles3, h3);
        
        // Test Case 4: Edge case - large pile
        System.out.println("\n--- Test Case 4 ---");
        int[] piles4 = {1000000000};
        int h4 = 2;
        printSolution(piles4, h4);
    }
    
    /**
     * Alternative solution using Math.ceil (might be slower due to floating point operations)
     * 
     * @param piles Array of banana piles
     * @param speed Eating speed
     * @param h Available hours
     * @return true if all bananas can be eaten
     */
    private static boolean canEatAllBananasAlternative(int[] piles, int speed, int h) {
        double totalHours = 0;
        
        for (int pile : piles) {
            totalHours += Math.ceil((double) pile / speed);
            
            if (totalHours > h) {
                return false;
            }
        }
        
        return totalHours <= h;
    }
}

