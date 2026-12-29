class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int maxLen = Integer.MIN_VALUE;
        int low = 0, high = 0;
        Map<Integer, Integer> freq = new HashMap<>();

        while(high < n){
            int fruit = fruits[high];
            freq.put(fruit, freq.getOrDefault(fruit, 0) + 1);

            while(freq.size() > 2){
                int leftFruit = fruits[low];
                freq.put(leftFruit, freq.get(leftFruit) - 1);
                if(freq.get(leftFruit) == 0){
                    freq.remove(leftFruit);
                }
                low++;
            }
                if(freq.size() <= 2){
                    int len = high -low + 1;
                    maxLen = Math.max(len, maxLen);
                }
        
            high++;
        }
        return maxLen == Integer.MIN_VALUE ? -1 : maxLen;
    }
}