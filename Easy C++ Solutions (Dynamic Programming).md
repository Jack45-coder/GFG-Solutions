## 01. Easy C++ Solutions (Dynamic Programming)

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/buy-and-sell-a-share-at-most-twice/1)

### Problem Description

**Task:** In daily share trading, a trader buys shares and sells them on the same day. If the trader is allowed to make at most 2 transactions in a day, find out the maximum profit that a share trader could have made. You are given an array prices[] representing stock prices throughout the day. Note that the second transaction can only start after the first one is complete (buy- > sell- > buy- > sell).Examples:Input: prices[] = [10, 22, 5, 75, 65, 80]

#### Examples

##### Example 1

- **Output:**
```text
100
```
- **Explanation:** Trader will buy at 2 and sells at 30. Profit earned in 1st transaction = 30 - 2 = 28. Then he buys at 8 and sell at 80. Profit earned in 2nd transaction = 80 - 8 = 72. Total profit earned = 28 + 72 = 100.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(n)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2026-12-26 00:53:47
- **Status:** Correct
- **Marks:** 8

```java
class Solution {
    public static int maxProfit(int[] prices) {
        // code here
        int n = prices.length;
        
        int buy1 = Integer.MAX_VALUE;
        int profit1 = 0;

        int buy2 = Integer.MAX_VALUE;
        int profit2 = 0;
        
        for(int i = 0; i < n; i++){
            int price = prices[i];
            
            buy1 = Math.min(buy1, price);
            profit1 = Math.max(profit1, price - buy1);
            
            buy2 = Math.min(buy2, price - profit1);
            profit2 = Math.max(profit2, price - buy2);
        }
        
        return profit2;
    }
}
```

*Generated on: 12/26/2026, 12:54:25 AM*