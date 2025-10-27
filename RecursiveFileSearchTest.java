package rules;
//Muhammad Hassan Irfan
//Qalam ID: 464849
import static org.junit.Assert.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class RecursiveFileSearchTest {

    private File rootDir;
    private File subDir1;
    private File subDir2;
    private File fileA;
    private File fileB;
    private File nestedFile;


    @Before
    public void setUp() throws IOException {
        rootDir = Files.createTempDirectory("testRoot").toFile();
        subDir1 = new File(rootDir, "subDir1");
        subDir2 = new File(rootDir, "subDir2");
        subDir1.mkdir();
        subDir2.mkdir();

        fileA = new File(rootDir, "fileA.txt");
        fileB = new File(subDir1, "fileB.txt");
        nestedFile = new File(subDir2, "nestedFile.txt");

        fileA.createNewFile();
        fileB.createNewFile();
        nestedFile.createNewFile();
    }

    @After
    public void tearDown() {
        deleteRecursive(rootDir);
    }

    private void deleteRecursive(File dir) {
        if (dir.isDirectory()) {
            for (File file : dir.listFiles()) {
                deleteRecursive(file);
            }
        }
        dir.delete();
    }


    @Test
    public void CaseSensitiveTrue() throws Exception {
        var method = RecursiveFileSearch.class.getDeclaredMethod("matches", String.class, String.class, boolean.class);
        method.setAccessible(true);

        boolean result = (boolean) method.invoke(null, "fileA.txt", "fileA.txt", true);
        assertTrue(result);
    }

    @Test
    public void testCaseSensitiveFalse_Ignored() throws Exception {
        var method = RecursiveFileSearch.class.getDeclaredMethod("matches", String.class, String.class, boolean.class);
        method.setAccessible(true);

        boolean result = (boolean) method.invoke(null, "FileA.txt", "filea.TXT", false);
        assertTrue(result);
    }

    @Test
    public void testCaseSensitiveFalse_Fail() throws Exception {
        var method = RecursiveFileSearch.class.getDeclaredMethod("matches", String.class, String.class, boolean.class);
        method.setAccessible(true);

        boolean result = (boolean) method.invoke(null, "fileA.txt", "wrong.txt", false);
        assertFalse(result);
    }

    // -------- Recursive Search Tests --------

    @Test
    public void testFindsSingleFile() throws Exception {
        var searchResultClass = Class.forName("rules.RecursiveFileSearch$SearchResult");
        var constructor = searchResultClass.getDeclaredConstructor(String.class);
        constructor.setAccessible(true);

        Object searchResult = constructor.newInstance("fileA.txt");

        var method = RecursiveFileSearch.class.getDeclaredMethod("searchRecursive", File.class, searchResultClass, boolean.class);
        method.setAccessible(true);

        method.invoke(null, rootDir, searchResult, true);

        var field = searchResultClass.getDeclaredField("foundPaths");
        field.setAccessible(true);
        List<String> found = (List<String>) field.get(searchResult);

        assertEquals(1, found.size());
        assertTrue(found.get(0).endsWith("fileA.txt"));
    }

    @Test
    public void testFindsMultipleFiles() throws Exception {
        File duplicate = new File(subDir2, "fileB.txt");
        duplicate.createNewFile();

        var searchResultClass = Class.forName("rules.RecursiveFileSearch$SearchResult");
        var constructor = searchResultClass.getDeclaredConstructor(String.class);
        constructor.setAccessible(true);

        Object searchResult = constructor.newInstance("fileB.txt");

        var method = RecursiveFileSearch.class.getDeclaredMethod("searchRecursive", File.class, searchResultClass, boolean.class);
        method.setAccessible(true);

        method.invoke(null, rootDir, searchResult, false);

        var field = searchResultClass.getDeclaredField("foundPaths");
        field.setAccessible(true);
        List<String> found = (List<String>) field.get(searchResult);

        assertEquals(2, found.size());
    }



    @Test
    public void testMain_InvalidDirectory() {
        String[] args = {"invalidPath", "fileA.txt"};
        RecursiveFileSearch.main(args);
        // Expect no exception and handled gracefully
    }

    @Test
    public void testMain_MissingArguments() {
        String[] args = {};
        RecursiveFileSearch.main(args);
        // Should print usage and exit gracefully
    }
}
