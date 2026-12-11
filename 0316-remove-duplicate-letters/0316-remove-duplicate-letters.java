import java.util.*;

class Solution {
    public String removeDuplicateLetters(String s) {
        int[] freq = new int[26];
        boolean[] visited = new boolean[26];

        // Count frequency of each character
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        Stack<Character> st = new Stack<>();

        // Process each character
        for (char c : s.toCharArray()) {
            freq[c - 'a']--; // one occurrence used

            // If already in stack, skip
            if (visited[c - 'a']) continue;

            // Maintain lexicographically smallest order
            while (!st.isEmpty() && c < st.peek() && freq[st.peek() - 'a'] > 0) {
                visited[st.pop() - 'a'] = false;
            }

            st.push(c);
            visited[c - 'a'] = true;
        }

        // Build result string
        StringBuilder sb = new StringBuilder();
        for (char c : st) sb.append(c);

        return sb.toString();
    }

}
