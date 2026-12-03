class Solution:
    def maxProfit(self, prices):
        min_price = float('inf')     # cheapest price seen so far
        best = 0                     # best profit so far, 0 = don't trade
        for price in prices:
            if price < min_price:
                min_price = price    # new lowest: a better day to buy
            else:
                # buy at min_price, sell today, keep the best
                best = max(best, price - min_price)
        return best
