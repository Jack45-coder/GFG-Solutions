## 01. Maximum Sum Subarray of Size K

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/max-sum-subarray-of-size-k5313/1)

### Problem Description

**Task:** Given an array of integers arr[] and a number k. Return the maximum sum of a subarray of size k.Note: A subarray is a contiguous part of any given array.Examples:Input: arr[] = [100, 200, 300, 400], k = 2

#### Examples

##### Example 1

- **Output:**
```text
400
```
- **Explanation:** arr_3 = 400, which is maximum.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (2)

#### Solution 1 (Java)

- **Submitted:** 2026-12-09 17:17:09
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        int n = arr.length;
        int low = 0, high = k-1;
        int res = Integer.MIN_VALUE;
        int sum = 0;
        
        for(int i = 0; i <= high; i++){
            sum += arr[i];
        }
        
        res = sum;
        
        while(high < n-1){
            sum -= arr[low];
            low++;
            high++;
            sum += arr[high];
            res = Math.max(res, sum);
        }
        return res;
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-07 12:09:06
- **Status:** Correct
- **Marks:** 2

```java
class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        int n = arr.length;
        if(n < 1 || k > n) return -1;
        int res = Integer.MIN_VALUE;
        int low = 0, high = k-1;
        int sum = 0;
        
        for(int i = 0; i <= high; i++){
            sum += arr[i];
        }
        
        res = sum;
        
        while(high < n-1){
            low++;
            high++;
            sum = sum - arr[low-1] + arr[high];
            res = Math.max(res, sum);
        }
        
        return res;
    }
}
```

*Generated on: 12/25/2026, 6:15:41 PM*