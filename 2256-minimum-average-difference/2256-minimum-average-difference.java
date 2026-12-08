class Solution {
    public int minimumAverageDifference(int[] nums) {
        long av1=0;
        long av2=0;
        long sum1 = 0;
        long sum2  = 0;
        long total=0;
        int n = nums.length;
        long diff = 0;
        long max= Integer.MAX_VALUE;
        int ans=0;
        if(n<=1) return 0;
        for(int x :nums){
            total += x;
        }
        for(int i =0;i<n;i++){
            sum1 += nums[i];
            sum2 = total - sum1;
            av1= sum1/(i+1);
            av2 = (n - i - 1 == 0) ? 0 : sum2 / (n - i - 1);
            diff = Math.abs(av1-av2);
            if(diff<max){
                max = diff;
                ans = i;
            }
        }
        return ans;
    }
}