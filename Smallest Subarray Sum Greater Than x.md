## 01. Smallest Subarray Sum Greater Than x

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/smallest-subarray-with-sum-greater-than-x5651/1?source=explore)

### Problem Description

**Task:** Given an integer x and an array of integers, arr[]. Find the length of the smallest subarray whose sum is strictly greater than x. If no such subarray exists, return 0.Examples:Input: x = 51, arr[] = [1, 4, 45, 6, 0, 19]

#### Examples

##### Example 1

- **Output:**
```text
0
```
- **Explanation:** No subarray has a sum greater than 100. Hence, the answer is 0.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (3)

#### Solution 1 (Java)

- **Submitted:** 2026-12-29 04:28:54
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public int smallestSubWithSum(int[] arr, int x) {
        // code here
        int n = arr.length;
        int minLen = Integer.MAX_VALUE;
        int sum = 0, low = 0, high = 0;
        
        while(high < n){
            sum += arr[high];
            
            while(sum > x){
                int len = high - low + 1;
                minLen = Math.min(len, minLen);
                
                sum -= arr[low];
                low++;
            }
            high++;
        }
        
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-29 04:27:25
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public int smallestSubWithSum(int[] arr, int x) {
        // code here
        int n = arr.length;
        int minLen = Integer.MAX_VALUE;
        int sum = 0, low = 0, high = 0;
        
        while(high < n){
            sum += arr[high];
            
            while(sum > x){
                int len = high - low + 1;
                minLen = Math.min(len, minLen);
                
                sum -= arr[low];
                low++;
            }
            high++;
        }
        
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}
```

#### Solution 3 (Java)

- **Submitted:** 2026-12-26 01:11:31
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public int smallestSubWithSum(int[] arr, int x) {
        // code here
        int n = arr.length;
        int low = 0, high = 0;
        int minLen = Integer.MAX_VALUE;
        int sum = 0;
        
        while(high < n){
            sum += arr[high];
            
            while(sum > x){
                int len = high -low + 1;
                minLen = Math.min(len, minLen);
                
                sum -= arr[low];
                low++;
            }
            high++;
        }
        
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}
```

*Generated on: 12/29/2026, 4:29:38 AM*