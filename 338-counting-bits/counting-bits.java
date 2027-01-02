class Solution {
    public int[] countBits(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i = 0; i<=n; i++){
            int cmt = 0;
            int num = i;
            while(num>0){
             cmt += num & 1;
             num = num>>1;
        }
            ans.add(cmt);
        }
        return ans.stream().mapToInt(i -> i).toArray();
    }
}