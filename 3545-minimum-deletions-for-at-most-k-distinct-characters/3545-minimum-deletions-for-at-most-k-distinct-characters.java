class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);

        int dist = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                dist++;
            }
        }

        int res = 0;

        for (int i = 0; i < 26 - k && dist > k; i++) {
            res += freq[i];
            if (freq[i] > 0) {
                dist--;
            }
        }

        return res;
    }
}