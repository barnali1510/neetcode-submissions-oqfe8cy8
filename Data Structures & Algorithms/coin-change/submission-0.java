class Solution {
    public int coinChange(int[] coins, int amount) {

        int[] dp = new int[amount+1];
        Arrays.fill(dp, amount+1);
        dp[0] = 0;

        for(int coin : coins) {
            for(int target=coin; target<=amount; target++) {
                dp[target] = Math.min(dp[target], 1+dp[target-coin]);
            }
        }

        return dp[amount] == amount+1 ? -1 : dp[amount];
        
    }
}
