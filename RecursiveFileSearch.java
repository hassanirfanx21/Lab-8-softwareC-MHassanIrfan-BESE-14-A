package rules;
//Muhammad Hassan Irfan
//Qalam ID: 464849
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class RecursiveFileSearch {
	/**

	@param 
    *       Actual name directory of the file or folder, enter the name of file or folder use " " if the
    *       directory or filename has gap in it, enter both of these as argc in commandline
    *       Enter true or false for case-sensitivity
    *           
    * 
    * @return
    *             return the path of the files/directory with number of occurance and path of each occurance
	*/
	

    // this is the inner class to store search results
    private static class SearchResult {
        String targetName;
        List<String> foundPaths = new ArrayList<>();

        SearchResult(String targetName) {
            this.targetName = targetName;
        }
    }

    public static void main(String[] args) {
        // this must have at least a directory path + one search name
        if (args.length < 2) {
            System.out.println("Usage: java RecursiveFileSearch <directoryPath> <name1> [<name2> ...]");
            return;
        }

        String directoryPath = args[0];
        File dir = new File(directoryPath);

        // Validate the given directory path
        if (!dir.exists() || !dir.isDirectory()) {
            System.out.println("Error: The specified directory does not exist or is not a directory.");
            return;
        }

        // this asks names to search (files or directories)
        List<SearchResult> results = new ArrayList<>();
        for (int i = 1; i < args.length; i++) {
            results.add(new SearchResult(args[i]));
        }

        // ask for case sensitivity
        Scanner sc = new Scanner(System.in);
        System.out.print("Is search to be case-sensitive? (true or false): ");
        boolean caseSensitive;
        try {
            caseSensitive = Boolean.parseBoolean(sc.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Invalid input. Defaulting to case-insensitive search.");
            caseSensitive = false;
        }

        System.out.println("\nSearching in directory: " + dir.getAbsolutePath());
        System.out.println("Case-sensitive: " + caseSensitive);
        System.out.println("-------------------------------------------");

        // Perform recursive search for each target
        for (SearchResult result : results) {
            searchRecursive(dir, result, caseSensitive);
        }

        // Print results
        for (SearchResult result : results) {
            if (result.foundPaths.isEmpty()) {
                System.out.println("Not found the file or directory: " + result.targetName);
            } else {
                System.out.println("File/Folder Found '" + result.targetName + "' (" + result.foundPaths.size() + " occurrences):");
                for (String path : result.foundPaths) {
                    System.out.println(" -> " + path);
                }
            }
            System.out.println("-------------------------------------------");
        }

        sc.close();
    }

    /**
     * this recursively searches through directories and subdirectories
     */
    private static void searchRecursive(File dir, SearchResult result, boolean caseSensitive) {
        File[] items = dir.listFiles();
        if (items == null) return;

        for (File item : items) {
            String itemName = item.getName();
            if (matches(itemName, result.targetName, caseSensitive)) {
                result.foundPaths.add(item.getAbsolutePath());
            }

            if (item.isDirectory()) {
                searchRecursive(item, result, caseSensitive);
            }
        }
    }

   
    private static boolean matches(String actual, String target, boolean caseSensitive) {
        return caseSensitive ? actual.equals(target) : actual.equalsIgnoreCase(target);
    }
}
