public class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length(), n = p.length();

        Boolean[][] memo = new Boolean[m + 1][n + 1];

        return dfs(0, 0, s, p, m, n, memo);
    }

    private boolean dfs(int i, int j, String s, String p,
                        int m, int n, Boolean[][] memo) {

        if (memo[i][j] != null) {
            return memo[i][j];
        }

        if (j == n) {
            return memo[i][j] = (i == m);
        }

        boolean match = i < m &&
                (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');

        if (j + 1 < n && p.charAt(j + 1) == '*') {
            boolean skip = dfs(i, j + 2, s, p, m, n, memo);

            boolean take = match &&
                    dfs(i + 1, j, s, p, m, n, memo);

            return memo[i][j] = skip || take;
        }

        if (match) {
            return memo[i][j] = dfs(i + 1, j + 1, s, p, m, n, memo);
        }

        return memo[i][j] = false;
    }
}