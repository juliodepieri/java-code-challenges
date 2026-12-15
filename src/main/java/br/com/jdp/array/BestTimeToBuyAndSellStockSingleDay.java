package br.com.jdp.array;

public class BestTimeToBuyAndSellStockSingleDay {

    // time complexity: O(N)
    // space complexity: O(1)
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length <= 1) {
            return 0;
        }

        int profitSoFar = 0;
        int min = prices[0];
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > min) {
                profitSoFar = Math.max(profitSoFar, prices[i] - min);
            } else {
                min = prices[i];
            }

        }

        return profitSoFar;
    }

    public int maxProfit2(int[] prices) {
        int min = prices[0];
        int profit = 0;
        for (int i = 0; i < prices.length; i++) {
            int cost = prices[i] - min;
            profit = Math.max(profit, cost);
            min = Math.min(min, prices[i]);
        }
        return profit;
    }

}
