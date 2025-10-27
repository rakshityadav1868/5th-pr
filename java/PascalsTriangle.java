import java.util.*;

/**
 * Pascal's Triangle Implementation in Java
 * 
 * This class generates and prints Pascal's Triangle where each number is the sum of
 * the two numbers directly above it. This pattern has applications in combinatorics,
 * probability, and binomial expansion.
 * 
 * Time Complexity: O(n^2) where n is the number of rows
 * Space Complexity: O(n^2) for storing the triangle
 * 
 * @author Hacktoberfest2025 Contributor
 */
public class PascalsTriangle {
    
    /**
     * Generates Pascal's Triangle for the given number of rows
     * 
     * @param numRows The number of rows in the triangle
     * @return A list of lists representing Pascal's Triangle
     */
    public static List<List<Integer>> generate(int numRows) {
        // Create the result list
        List<List<Integer>> triangle = new ArrayList<>();
        
        // Handle edge case: zero or negative rows
        if (numRows <= 0) {
            return triangle;
        }
        
        // Generate the first row [1]
        List<Integer> firstRow = new ArrayList<>();
        firstRow.add(1);
        triangle.add(firstRow);
        
        // Generate subsequent rows
        for (int i = 1; i < numRows; i++) {
            List<Integer> currentRow = new ArrayList<>();
            List<Integer> previousRow = triangle.get(i - 1);
            
            // First element is always 1
            currentRow.add(1);
            
            // Each element (except first and last) is the sum of 
            // the two elements above it from the previous row
            for (int j = 1; j < i; j++) {
                int sum = previousRow.get(j - 1) + previousRow.get(j);
                currentRow.add(sum);
            }
            
            // Last element is always 1
            currentRow.add(1);
            
            triangle.add(currentRow);
        }
        
        return triangle;
    }
    
    /**
     * Prints Pascal's Triangle in a formatted way
     * 
     * @param triangle The Pascal's Triangle to print
     */
    public static void printTriangle(List<List<Integer>> triangle) {
        if (triangle.isEmpty()) {
            System.out.println("Triangle is empty.");
            return;
        }
        
        int numRows = triangle.size();
        
        // Calculate width for formatting (width of the last row)
        int maxWidth = triangle.get(numRows - 1).size() * 3;
        
        // Print each row centered
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = triangle.get(i);
            
            // Calculate padding for centering
            int totalSpaces = (maxWidth - (row.size() * 3)) / 2;
            
            // Print left padding
            for (int j = 0; j < totalSpaces; j++) {
                System.out.print(" ");
            }
            
            // Print the row elements
            for (int j = 0; j < row.size(); j++) {
                System.out.printf("%3d", row.get(j));
            }
            
            System.out.println();
        }
    }
    
    /**
     * Prints Pascal's Triangle in a simple left-aligned format
     * 
     * @param triangle The Pascal's Triangle to print
     */
    public static void printTriangleSimple(List<List<Integer>> triangle) {
        System.out.println("\nPascal's Triangle:");
        for (List<Integer> row : triangle) {
            for (int num : row) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
    
    /**
     * Main method to demonstrate Pascal's Triangle generation
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Pascal's Triangle Generator ===");
        System.out.print("Enter the number of rows: ");
        
        int numRows = scanner.nextInt();
        
        // Validate input
        if (numRows <= 0) {
            System.out.println("Please enter a positive number of rows.");
            scanner.close();
            return;
        }
        
        // Generate Pascal's Triangle
        List<List<Integer>> triangle = generate(numRows);
        
        // Print the triangle in simple format
        printTriangleSimple(triangle);
        
        System.out.println("\n=== Formatted Triangle ===");
        printTriangle(triangle);
        
        // Print the triangle as a list for verification
        System.out.println("\n=== Triangle Data ===");
        for (int i = 0; i < triangle.size(); i++) {
            System.out.println("Row " + i + ": " + triangle.get(i));
        }
        
        scanner.close();
    }
}

