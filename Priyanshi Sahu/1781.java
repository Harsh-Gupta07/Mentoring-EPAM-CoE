
class Solution {
    public int beautySum(String s) {

        int ans = 0;

        for (int i = 0; i < s.length(); i++) {

            int[] freq = new int[26];

            for (int j = i; j < s.length(); j++) {

                // Update character frequency
                freq[s.charAt(j) - 'a']++;

                int max = 0;
                int min = Integer.MAX_VALUE;

                // Find maximum and minimum frequency
                for (int k = 0; k < 26; k++) {

                    if (freq[k] > 0) {
                        max = Math.max(max, freq[k]);
                        min = Math.min(min, freq[k]);
                    }
                }

                // Add beauty of current substring
                ans += max - min;
            }
        }

        return ans;
    }
}
