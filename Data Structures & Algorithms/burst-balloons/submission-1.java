public class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;

        int[] arr = new int[n + 2];
        arr[0] = 1;
        arr[n + 1] = 1;

        for (int i = 0; i < n; i++) {
            arr[i + 1] = nums[i];
        }

        int[][] memo = new int[n + 2][n + 2];

        return dfs(1, n, arr, memo);
    }

    private int dfs(int left, int right, int[] nums, int[][] memo) {
        if (left > right) {
            return 0;
        }

        if (memo[left][right] != 0) {
            return memo[left][right];
        }

        int maxCoins = 0;

        for (int i = left; i <= right; i++) {
            int coins = nums[left - 1] * nums[i] * nums[right + 1];

            coins += dfs(left, i - 1, nums, memo);
            coins += dfs(i + 1, right, nums, memo);

            maxCoins = Math.max(maxCoins, coins);
        }

        return memo[left][right] = maxCoins;
    }
}