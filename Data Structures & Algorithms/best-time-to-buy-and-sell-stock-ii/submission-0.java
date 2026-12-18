class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;
        int l = 0;
        int r = 1;
        while (r < prices.length) {
            if (prices[l] < prices[r]) {
                res += prices[r] - prices[l];
            }
            l++;
            r++;
        }
        return res;
    }
}