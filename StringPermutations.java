package rules;
//Muhammad Hassan Irfan
//Qalam ID: 464849
import java.util.*;


 
public class StringPermutations {

    /**
     * 
     * @param str
     *            The input string for which permutations are to be generated
     * @param includeDuplicates
     *            If false, duplicate permutations (caused by repeated characters)
     *            are removed.
     * @return A list of all permutations of the string. If includeDuplicates is
     *         false, all duplicates are filtered out
     
     */
    public static List<String> generatePermutationsRecursive(String str, boolean includeDuplicates) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Input string cannot be null or empty.");
        }

        List<String> result = new ArrayList<>();
        generatePermutations ("", str, result);

        if (!includeDuplicates) {
            Set<String> unique = new LinkedHashSet<>(result);
            result = new ArrayList<>(unique);
        }

        return result;
    }

    // Helper recursive function to generate permutations
    private static void generatePermutations (String prefix, String remaining, List<String> result) {
        if (remaining.isEmpty()) {
            result.add(prefix);
            return;
        }

        for (int i = 0; i < remaining.length(); i++) {
            String newPrefix = prefix + remaining.charAt(i);
            String newRemaining = remaining.substring(0, i) + remaining.substring(i + 1);
            generatePermutations (newPrefix, newRemaining, result);
        }
    }

    /**
     * Generates all permutations of a string iteratively (non-recursive version)
     * using Heap’s algorithm.
     * 
     * @param str
     *            The input string for which permutations are to be generated.
     * @param includeDuplicates
     *            If false, duplicate permutations are removed.
     * @return A list of all permutations of the string.
    
     */
    public static List<String> generatePermutationsIterative(String str, boolean includeDuplicates) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Input string cannot be null or empty.");
        }

        List<String> result = new ArrayList<>();
        char[] arr = str.toCharArray();
        int n = arr.length;
        int[] c = new int[n];
        result.add(new String(arr));

        int i = 0;
        while (i < n) {
            if (c[i] < i) {
                if (i % 2 == 0) {
                    swap(arr, 0, i);
                } else {
                    swap(arr, c[i], i);
                }
                result.add(new String(arr));
                c[i]++;
                i = 0;
            } else {
                c[i] = 0;
                i++;
            }
        }

        if (!includeDuplicates) {
            Set<String> unique = new LinkedHashSet<>(result);
            result = new ArrayList<>(unique);
        }

        return result;
    }
//this is helper funciotn is made
    // Swap helper for iterative version
    private static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Main method to handle user input
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter a string: ");
            String input = sc.nextLine();

            System.out.print("Include duplicate permutations? (true/false): ");
            boolean includeDuplicates = sc.nextBoolean();

            System.out.print("Use recursive version? (true/false): ");
            boolean useRecursive = sc.nextBoolean();

            List<String> permutations;
            long startTime = System.nanoTime();

            if (useRecursive) {
                permutations = generatePermutationsRecursive(input, includeDuplicates);
            } else {
                permutations = generatePermutationsIterative(input, includeDuplicates);
            }

            long endTime = System.nanoTime();

            System.out.println("\nGenerated Permutations:");
            for (String perm : permutations) {
                System.out.println(perm);
            }

            System.out.println("\nTotal permutations: " + permutations.size());
            System.out.printf("Execution Time: %.4f ms\n", (endTime - startTime) / 1_000_000.0);

            System.out.println("\nTime Complexity: O(n!) where n is the length of the string.");
            System.out.println("Recursive and iterative versions have the same complexity; "
                    + "");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
