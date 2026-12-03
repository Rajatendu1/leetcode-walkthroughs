import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // signature (sorted letters) -> words that share it
        Map<String, List<String>> groups = new HashMap<>();
        for (String word : strs) {
            char[] letters = word.toCharArray();
            // eat, tea, ate all become "aet"
            Arrays.sort(letters);
            // arrays make bad map keys, so turn the letters into a String
            String key = new String(letters);
            // first word with this signature opens a new bin
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        // each bin is one group of anagrams
        return new ArrayList<>(groups.values());
    }
}
