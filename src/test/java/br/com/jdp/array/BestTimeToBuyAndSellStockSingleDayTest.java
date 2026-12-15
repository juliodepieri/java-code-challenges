package br.com.jdp.array;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BestTimeToBuyAndSellStockSingleDayTest {

    @Test
    public void case1() {
        int[] prices = {7, 1, 5, 3, 6, 4};
        assertThat(new BestTimeToBuyAndSellStockSingleDay().maxProfit(prices)).isEqualTo(5);
    }

    @Test
    public void case2() {
        int[] prices = {7, 2, 10, 1, 6, 8};
        assertThat(new BestTimeToBuyAndSellStockSingleDay().maxProfit(prices)).isEqualTo(8);
    }

    @Test
    public void case3() {
        int[] prices = {7, 6, 4, 3, 1};
        assertThat(new BestTimeToBuyAndSellStockSingleDay().maxProfit(prices)).isEqualTo(0);
    }

    @Test
    public void case4() {
        int[] prices = {1, 2, 3, 4};
        assertThat(new BestTimeToBuyAndSellStockSingleDay().maxProfit(prices)).isEqualTo(3);
    }

}