
class Solution {
    Boolean[][] memo;

    public boolean isMatch(String s, String p) {
        memo = new Boolean[s.length() + 1][p.length() + 1];

        return solve(0, 0, s, p);
    }

    private boolean solve(int i, int j, String s, String p) {

        if (memo[i][j] != null) {
            return memo[i][j];
        }

        if (j == p.length()) {
            return i == s.length();
        }

        boolean firstMatch = i < s.length() &&
                (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');

        boolean result;

        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {

            // Case 1: Ignore current character and '*'
            // Case 2: Match one character and stay at same pattern
            result = solve(i, j + 2, s, p) ||
                    (firstMatch && solve(i + 1, j, s, p));

        } else {

            // Move both string and pattern forward
            result = firstMatch && solve(i + 1, j + 1, s, p);
        }

        memo[i][j] = result;

        return result;
    }
}
