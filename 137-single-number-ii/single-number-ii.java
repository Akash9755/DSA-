class Solution {
    public int singleNumber(int[] nums) {
        int ans = 0;
        for(int bit=0; bit<32; bit++){
            int bitcmt=0;
            for(int num : nums){
                if(((num >> bit) & 1 )!= 0){
                    bitcmt++;
                }
            }
            if(bitcmt % 3 != 0){
                ans = ans | (1<<bit);
            }
        }
        return ans;
    }
}