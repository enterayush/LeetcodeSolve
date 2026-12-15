class Solution {
    private boolean checkPrime(int n){
        if(n<=1){
            return false;
        }
        int max=(int)Math.sqrt(n);
        for(int i=2; i<=max; i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public int diagonalPrime(int[][] nums) {
        int prime=Integer.MIN_VALUE;
        int n=nums.length;

        for(int i=0;i<n; i++){
            for(int j=0; j<n; j++){
                if(i==j || i+j ==n-1){
                    if(checkPrime(nums[i][j])){
                        prime=Math.max(prime,nums[i][j]);
                    }
                }
            }
        }
        return (prime==Integer.MIN_VALUE)?0:prime;
    }
}