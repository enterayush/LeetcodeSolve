class Solution {
    public int smallestEvenMultiple(int n) {
        if(n%2==0) return n;
        int temp = n;
        n++;
        while(true){
            if(n%2==0 && n%temp==0) return n;
            n++;
        }
    }
}