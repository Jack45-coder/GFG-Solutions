## 01. Smallest Window With 0, 1 and 2

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/smallest-window-containing-0-1-and-2--170637/1?source=explore)

### Problem Description

**Task:** Given a string s consisting only of the characters '0', '1' and '2', determine the length of the smallest substring that contains all three characters at least once.If no such substring exists, return -1.Examples :Input: s = "10212"

#### Examples

##### Example 1

- **Output:**
```text
-1
```
- **Explanation:** The character '0' is not present in the string, so no substring can contain all three characters '0', '1', and '2'. Hence, the answer is -1.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (2)

#### Solution 1 (Java)

- **Submitted:** 2026-12-29 04:19:36
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public int smallestSubstring(String s) {
        // code here
       int n = s.length();
       int minLen = Integer.MAX_VALUE;
       Map<Character, Integer> freq = new HashMap<>();
        
       int low = 0, high = 0;
       
       while(high < n){
           char ch = s.charAt(high);
           freq.put(ch, freq.getOrDefault(ch, 0) + 1);
           
           while(freq.size() == 3){
               int len = high - low + 1;
               minLen = Math.min(len, minLen);
               
               char leftChar = s.charAt(low);
               freq.put(leftChar, freq.get(leftChar)-1);
               if(freq.get(leftChar) == 0){
                   freq.remove(leftChar);
               }
               low++;
           }
         high++;
       }
       
       return minLen == Integer.MAX_VALUE ? -1 : minLen;
    }
};
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-26 14:15:53
- **Status:** Correct
- **Marks:** 2

```java
class Solution {
    public int smallestSubstring(String s) {
        // code here
        int n = s.length();
        int minLen = Integer.MAX_VALUE;
        Map<Character, Integer> freq = new HashMap<>();
        int low = 0, high = 0;
        
        for(high = 0; high < n; high++){
            char ch = s.charAt(high);
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
            
            while(freq.size() == 3){
                int len = high - low + 1;
                minLen = Math.min(len, minLen);
                
                char leftChar = s.charAt(low);
                freq.put(leftChar, freq.get(leftChar) -1);
                if(freq.get(leftChar) == 0){
                    freq.remove(leftChar);
                }
                
                low++;
            }
        }
        
        return minLen == Integer.MAX_VALUE ? -1 : minLen;
    }
};
```

*Generated on: 12/29/2026, 4:20:09 AM*