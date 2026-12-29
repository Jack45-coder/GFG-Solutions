## 01. 75 DAYS GFG POTD ARTICLE CHALLENGE CHALLENGE(DAY 2/75)

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/longest-k-unique-characters-substring0853/1)

### Problem Description

**Task:** You are given a string s consisting only lowercase alphabets and an integer k. Your task is to find the length of the longest substring that contains exactly k distinct characters.Note : If no such substring exists, return -1. Examples:Input: s = "aabacbebebe", k = 3

#### Examples

##### Example 1

- **Output:**
```text
7
```
- **Explanation:** The longest substring with exactly 3 distinct characters is "cbebebe", which includes 'c', 'b', and 'e'.

##### Example 2

- **Input:**
```text
s = "aaaa", k = 2
```
- **Output:**
```text
7
```
- **Explanation:** The entire string "aabaaab" has exactly 2 unique characters 'a' and 'b', making it the longest valid substring.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (2)

#### Solution 1 (Java)

- **Submitted:** 2026-12-29 09:06:41
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public int longestKSubstr(String s, int k) {
        // code here
        int n = s.length();
        int low = 0, high = 0, res = Integer.MIN_VALUE;
        
        Map<Character, Integer> freq = new HashMap<>();
        
        while(high < n){
            char ch = s.charAt(high);
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
            
            while(freq.size() > k){
                char leftCh = s.charAt(low);
                freq.put(leftCh, freq.get(leftCh)-1);
                
                if(freq.get(leftCh) == 0){
                    freq.remove(leftCh);
                }
                
                low++;
            }
            if(freq.size() == k){
                res = Math.max(res, high-low+1);
            }
            high++;
        }
        
        return res == Integer.MIN_VALUE ? -1 : res;
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-09 16:38:19
- **Status:** Correct
- **Marks:** 4

```java
class Solution {
    public int longestKSubstr(String s, int k) {
        // code here
        int n = s.length();
        int low = 0, res = -1;
        
        Map<Character, Integer> freq = new HashMap<>();
        
        for(int high = 0; high < n; high++){
            char ch = s.charAt(high);
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
            
            while(freq.size() > k){
                char leftChar = s.charAt(low);
                freq.put(leftChar, freq.get(leftChar) -1);
                if(freq.get(leftChar) == 0){
                    freq.remove(leftChar);
                }
                low++;
            } 
            
            if(freq.size() == k){
                res = Math.max(res, high - low + 1);
            }
            
        }
        return res;
    }
}
```

*Generated on: 12/29/2026, 9:08:00 AM*