## 01. Count Triplets with Sum Smaller Than X

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/count-triplets-with-sum-smaller-than-x5549/1)

### Problem Description

**Task:** Given an array arr[] of distinct integers and an integer sum, count the number of unique triplets of elements whose sum is strictly less than sum. A triplet is identified only by the three elements it contains, so different permutations of the same three elements are counted as one triplet.

#### Examples

##### Example 1

- **Input:**
```text
sum = 2, arr[] = [-2, 0, 1, 3]
```
- **Output:**
```text
2
```
- **Explanation:** Triplets with sum less than 2 are (-2, 0, 1) and (-2, 0, 3).

##### Example 2

- **Input:**
```text
sum = 12, arr[] = [5, 1, 3, 4, 7]
```
- **Output:**
```text
4
```
- **Explanation:** Triplets with sum less than 12 are (1, 3, 4), (5, 1, 3), (1, 3, 7) and (5, 1, 4).

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n^2)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (5)

#### Solution 1 (Java)

- **Submitted:** 2026-12-29 04:48:40
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    int countTriplets(int sum, int arr[]) {
        // code here
        int ans = 0;
        int n = arr.length;
        Arrays.sort(arr);
        for(int i = 0; i < n-2; i++){
            int left = i+1;
            int right = n-1;
            
            while(left < right){
                int pairSum = arr[i] + arr[left] + arr[right];
                
                if(pairSum >= sum){
                    right--;
                }else{
                    ans = ans + right - left;
                    left++;
                }
            }
        }
        return ans;
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-06 22:22:48
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    int countTriplets(int sum, int arr[]) {
        // code here
        int ans = 0;
        int n = arr.length;
        Arrays.sort(arr);
        for(int i = 0; i < n-2; i++){
            int st = i+1, end = n-1;
            while(st < end){
                int tripSum = arr[i] + arr[st] + arr[end];
                if(tripSum >= sum){
                    end--;
                }else{  
                    ans = ans + end - st;
                    st++;
                }
            }
        }
        return ans;
    }
}
```

#### Solution 3 (Java)

- **Submitted:** 2026-11-27 23:35:13
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    int countTriplets(int sum, int arr[]) {
        // code here
        int n = arr.length;
        int ans = 0;
        Arrays.sort(arr);
        for(int i = 0; i < n-2; i++){
            int left = i+1;
            int right = n-1;
            while(left < right){
                int pairSum = arr[i] + arr[left] + arr[right];
                if(pairSum >= sum) right--;
                else{
                    ans += right-left;
                    left++;
                }
            }
        }
        return ans;
    }
}
```

#### Solution 4 (Java)

- **Submitted:** 2026-11-27 23:32:38
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    int countTriplets(int sum, int arr[]) {
        // code here
        int n = arr.length;
        int ans = 0;
        Arrays.sort(arr);
        for(int i = 0; i < n-2; i++){
            int left = i+1;
            int right = n-1;
            while(left < right){
                int pairSum = arr[i] + arr[left] + arr[right];
                if(pairSum >= sum) right--;
                else{
                    ans += right-left;
                    left++;
                }
            }
        }
        return ans;
    }
}
```

#### Solution 5 (Java)

- **Submitted:** 2026-11-27 23:29:53
- **Status:** Correct
- **Marks:** 4

```java
class Solution {
    int countTriplets(int sum, int arr[]) {
        // code here
        int n = arr.length;
        int ans = 0;
        Arrays.sort(arr);
        for(int i = 0; i < n-2; i++){
            int left = i+1;
            int right = n-1;
            while(left < right){
                int pairSum = arr[i] + arr[left] + arr[right];
                if(pairSum >= sum) right--;
                else{
                    ans += right-left;
                    left++;
                }
            }
        }
        return ans;
    }
}
```

*Generated on: 12/29/2026, 4:49:15 AM*