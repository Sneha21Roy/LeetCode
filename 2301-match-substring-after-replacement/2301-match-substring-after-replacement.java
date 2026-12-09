
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        // Store allowed replacements
        for (int i = 0; i < mappings.length; i++) {
            char from = mappings[i][0];
            char to = mappings[i][1];

            map[from][to] = true;
        }

        // Check every possible starting index
        for (int i = 0; i <= s.length() - sub.length(); i++) {

            boolean match = true;

            for (int j = 0; j < sub.length(); j++) {

                char a = s.charAt(i + j);
                char b = sub.charAt(j);

                // Characters should be equal or replaceable
                if (a != b && !map[b][a]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
