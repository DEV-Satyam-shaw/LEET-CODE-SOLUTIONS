class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> idxmap = new HashMap<>();
        for(int i = 0; i < nums.length;i++){
            idxmap.put(nums[i],i);
        }

        for(int[] x : operations){
            int oldval = x[0];
            int newval = x[1];

            int idx = idxmap.get(oldval);
            nums[idx] = newval;
            
            idxmap.remove(oldval);
            idxmap.put(newval , idx);
        }
        return nums;
    }
}