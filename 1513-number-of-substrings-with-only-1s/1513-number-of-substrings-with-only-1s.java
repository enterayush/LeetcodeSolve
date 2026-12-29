class Solution {
    public int numSub(String s) {
       long count=0;
        long ans=0;
        int MOD=1000000007;
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch == '1') count++;
            else{
                if(count>0){
                    ans += (count*(count+1)/2)%MOD;
                    count=0;
                }
            }
        }
        if(count>0){
            ans += ((count*(count+1))/2)%MOD;
        }
        return (int) ans%MOD;

    }
}