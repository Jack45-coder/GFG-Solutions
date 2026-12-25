## 01. First and Second Smallests

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/find-the-smallest-and-second-smallest-element-in-an-array3226/1)

### Problem Description

**Task:** Given an array, arr[] of integers, your task is to return the smallest and second smallest element in the array. If the smallest and second smallest do not exist, return -1.Examples:Input: arr[] = [2, 4, 3, 5, 6]

#### Examples

##### Example 1

- **Output:**
```text
[-1]
```
- **Explanation:** Only element is 1 which is smallest, so there is no second smallest element.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (2)

#### Solution 1 (Java)

- **Submitted:** 2026-12-25 18:41:39
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public ArrayList<Integer> minAnd2ndMin(int[] arr) {
        // code here
        int n = arr.length;
        ArrayList<Integer> res = new ArrayList<>();
        
        int smallest = arr[0];
        int smallest2nd = Integer.MAX_VALUE;
        
        for(int i = 1; i < n; i++){
            if(arr[i] < smallest){
                smallest2nd = smallest;
                smallest = arr[i];
            }else if(arr[i] > smallest && arr[i] < smallest2nd){
                smallest2nd = arr[i];
            }
        }
        if(smallest2nd == Integer.MAX_VALUE){
            res.add(-1);
            return res;
        }
        
        res.add(smallest);
        res.add(smallest2nd);
        
        return res;
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-16 21:17:53
- **Status:** Correct
- **Marks:** 2

```java
class Solution {
    public ArrayList<Integer> minAnd2ndMin(int[] arr) {
        // code here
        int n = arr.length;
        ArrayList<Integer> res = new ArrayList<>();
        
        int min = arr[0];
        int min2nd = Integer.MAX_VALUE;
        
        for(int i = 1; i < n; i++){
            if(arr[i] < min){
                min2nd = min;
                min = arr[i];
                
            }else if (arr[i] > min && arr[i] < min2nd){
                min2nd = arr[i];
            }
        }
        if(min2nd == Integer.MAX_VALUE){
            res.add(-1);
            return res;
        }
        
        res.add(min);
        res.add(min2nd);
        return res;
    }
}
```

*Generated on: 12/25/2026, 6:43:00 PM*