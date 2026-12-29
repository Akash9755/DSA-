class Solution {
    public int minBitFlips(int start, int goal) {
        int cmt = 0;
       int xor =  start ^ goal;
       while(xor != 0){
           cmt += xor & 1;
           xor >>=1;
       }
       return cmt;
    }
}