## 01. Segregate 0s and 1s

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/segregate-0s-and-1s5106/1)

### Problem Description

**Task:** Given an array arr[] consisting of only 0's and 1's. Modify the array in-place to segregate 0s onto the left side and 1s onto the right side of the array. Examples :Input: arr[] = [0, 1, 0, 1, 0, 0, 1, 1, 1, 0]

#### Examples

##### Example 1

- **Output:**
```text
[1, 1]
```
- **Explanation:** There are no 0s in the given array, so the modified array is [1, 1]

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (2)

#### Solution 1 (Java)

- **Submitted:** 2026-12-06 21:16:27
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    void segregate0and1(int[] arr) {
        // code here
        int n = arr.length;
        if(n < 1) return;
        int st = 0, end = n-1;
        while(st < end){
            if(arr[st] == 0) st++;
            else if(arr[end] == 1) end--;
            else{
                swap(arr, st, end);
                st++;
                end--;
            }
        }
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-11-28 23:02:46
- **Status:** Correct
- **Marks:** 2

```java
class Solution {
    void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    void segregate0and1(int[] arr) {
        // code here
        int n = arr.length;
        int st = 0, end = n-1;
        while(st < end){
            if(arr[st] == 0) st++;
            else if(arr[end] == 1) end--;
            else{
                swap(arr, st, end);
                st++;
                end--;
            }
        }
    }
}
```

*Generated on: 12/6/2026, 9:17:40 PM*