package arrays_strings;

public class BestTimeToBuyAndSellStock {
  public int maxProfit(int[] prices) {
    //prices = [7,1,5,3,6,4]
    // returns 6 -1 = 5
    // price of stock on ith day.
    // Must be in chronological order of day


    //brute force
    int highestProfit = 0;
    int lowestPrice = prices[0];

    for (int i = 1; i < prices.length; i++) {
      int difference = prices[i] - lowestPrice;
      highestProfit = Math.max(difference, highestProfit);

      lowestPrice = Math.min(lowestPrice, prices[i]);
    }

    return highestProfit;
  }

  public static void main(String[] args) {
    BestTimeToBuyAndSellStock service = new BestTimeToBuyAndSellStock();

    int result1 = service.maxProfit(new int[]{7, 1, 5, 3, 6, 4});
    System.out.println(result1); // expected 5, got 4

    int result2 = service.maxProfit(new int[]{7,6,4,3,1});
    System.out.println(result2); //expected 0, got 6
  }
}

