class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int profit = 0;
        int min = prices[0];
        for(int i = 0; i<n; i++){
            if(min > prices[i]){
                min = prices[i];
            }
            int currentprofit = prices[i] - min;
            if(currentprofit > profit){
                profit = currentprofit;
            }
    }
    return profit;
    }
}
public class Bestpricetobuyanssellstock {
    public static void main(String[] args) {
        maximumcount solution = new maximumcount();
        int[] prices = {7, 1, 5, 3, 6, 4};
        int result = solution.maxProfit(prices);
        System.out.println("Maximum profit: " + result);
    }
}