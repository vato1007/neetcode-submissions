public class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();

        int[][] memo = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                memo[i][j] = -1;
            }
        }

        return dfs(0, 0, word1, word2, m, n, memo);
    }

    private int dfs(int i, int j, String word1, String word2,
                    int m, int n, int[][] memo) {

        if (i == m) return n - j;
        if (j == n) return m - i;

        if (memo[i][j] != -1) {
            return memo[i][j];
        }

        if (word1.charAt(i) == word2.charAt(j)) {
            return memo[i][j] = dfs(i + 1, j + 1, word1, word2, m, n, memo);
        }

        int insert = dfs(i, j + 1, word1, word2, m, n, memo);
        int delete = dfs(i + 1, j, word1, word2, m, n, memo);
        int replace = dfs(i + 1, j + 1, word1, word2, m, n, memo);

        return memo[i][j] = 1 + Math.min(insert, Math.min(delete, replace));
    }
}