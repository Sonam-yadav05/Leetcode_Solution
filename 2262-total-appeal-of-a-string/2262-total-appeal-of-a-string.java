class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last,-1);

        long curr = 0;
        long res = 0;

        for(int i=0;i<s.length();i++){
            curr += (i-last[s.charAt(i)-'a']);
            res += curr;
            last[s.charAt(i)-'a'] = i;

        }
        return res;
        
    }
}