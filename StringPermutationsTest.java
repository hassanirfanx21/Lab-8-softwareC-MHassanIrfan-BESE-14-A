package rules;

//Muhammad Hassan Irfan
//464849

import static org.junit.Assert.*;
import java.util.*;
import org.junit.Test;
 
public class StringPermutationsTest {

    // 1️⃣ Test basic recursive permutation generation
    @Test
    public void testRecursive_SimpleStringfunc() {
        List<String> perms = StringPermutations.generatePermutationsRecursive("abc", true);
        assertEquals(6, perms.size());  // here i expect it to be 3! = 6
        assertTrue(perms.contains("abc"));
        assertTrue(perms.contains("cba"));
    }

    // 2️⃣ Test recursive with duplicate characters (include duplicates = false)
    @Test
    public void testRecursive_RemoveDuplicatesfunc() {
        List<String> perms = StringPermutations.generatePermutationsRecursive("aab", false);
        assertEquals(3, perms.size());  // this give unique permutatte aab, aba, baa
        assertTrue(perms.contains("aab"));
        assertTrue(perms.contains("aba"));
        assertTrue(perms.contains("baa"));
    }

    @Test
    public void testIterative_SimpleStringfunc() {
        List<String> perms = StringPermutations.generatePermutationsIterative("abc", true);
        assertEquals(6, perms.size());
        assertTrue(perms.contains("abc"));
        assertTrue(perms.contains("bac"));
    }

    @Test
    public void testIterative_RemoveDuplicatesfunc() {
        List<String> perms = StringPermutations.generatePermutationsIterative("aab", false);
        assertEquals(3, perms.size());
        assertTrue(perms.contains("aab"));
        assertTrue(perms.contains("aba"));
        assertTrue(perms.contains("baa"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRecursiveEmptyStringThrowsException() {
        StringPermutations.generatePermutationsRecursive("", true);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testIterativeNullInputThrowsException() {
        StringPermutations.generatePermutationsIterative(null, true);
    }
}
