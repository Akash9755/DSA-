class Solution {
    public int hammingWeight(int n) {
        int cmt = 0;
        while(n>1){
            cmt += (n&1);
            n >>= 1;
        }
        if(n == 1){
            cmt +=1;
        }
        return cmt;
    }
}