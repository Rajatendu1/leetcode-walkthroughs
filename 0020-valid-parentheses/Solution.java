import java.util.*;

class Solution {
    public boolean isValid(String s) {
        // odd length can never pair up, bounce it at the door
        if (s.length() % 2 == 1) return false;
        // the stack holds openers that are still waiting for a partner
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            // opener: it has to wait, so push it
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                // closer: the top must be its matching opener
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == ']' && top != '[') return false;
                if (c == '}' && top != '{') return false;
            }
        }
        // an opener still waiting never found its closer
        return stack.isEmpty();
    }
}
