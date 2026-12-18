class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int cnt=0;
        for(int i=0;i<nums.length;i+=2){
            cnt++;
        }
        return cnt;
    }
}