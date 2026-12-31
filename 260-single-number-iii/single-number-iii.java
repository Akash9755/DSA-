class Solution {
    public int[] singleNumber(int[] nums) {
        HashMap<Integer,Integer> freq = new HashMap<>();
          ArrayList<Integer> ans = new ArrayList<>();
          for(int i=0; i<nums.length; i++){
              freq.put(nums[i],freq.getOrDefault(nums[i],0)+1);
          }
          for(int num : freq.keySet()){
              if(freq.get(num) == 1){
                 ans.add(num);
              }
          }
          return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}