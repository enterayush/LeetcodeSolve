class Solution {
    public int longestContinuousSubstring(String s) {
        int count=1;
        int ans=0;

        for(int i=1; i<s.length(); i++){
            char ch=s.charAt(i-1);
            char ch1=s.charAt(i);

            if(ch+1==ch1){
                count++;
            }else{
                ans=Math.max(ans,count);
                count=1;
            }
        }
        ans=Math.max(ans,count);
        return ans;
    }
}