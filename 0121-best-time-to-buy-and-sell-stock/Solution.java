class Solution {
    public int maxProfit(int[] prices) {
        // cheapest price seen so far (the best day to have bought)
        int minPrice = Integer.MAX_VALUE;
        // best profit found so far, 0 means "don't trade"
        int best = 0;
        for (int price : prices) {
            if (price < minPrice) {
                // new lowest price: a better day to buy
                minPrice = price;
            } else {
                // otherwise: buy at minPrice, sell today, keep the best
                best = Math.max(best, price - minPrice);
            }
        }
        return best;
    }
}
