class Solution {
    public boolean isPowerOfFour(int n) {
        if(n<=0){
            return false;
        }
        long c = 1;

        while (c < n) {
            c = c * 4;
        }
        return c == n;
    }
}