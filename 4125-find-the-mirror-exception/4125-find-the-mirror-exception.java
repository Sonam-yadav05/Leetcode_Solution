class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int x : nums){
            set.add(x);
        }
        for(int x : set){
            int num = x;
            int rev = 0;
            while(num >0){
                rev = rev*10 +num%10;
                num = num/10;
            }
            if(!set.contains(rev)){
                return x;
            }
        }
        return -1;
        
    }
}