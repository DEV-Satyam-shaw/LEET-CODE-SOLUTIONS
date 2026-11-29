class Solution {
    public List<String> summaryRanges(int[] nums) {

        List<String> ans = new ArrayList<>();
        int n = nums.length;
        if(n == 0) return ans;
        int first = nums[0];
        int last = -1;
        int i = 0;

        while(i < n-1){
            if(nums[i+1] - nums[i] == 1){
                i++;
            } else {
                last = nums[i];
                if(first != last){
                    ans.add(first+"->"+last);
                }else{
                    ans.add(String.valueOf(first));
                }
                i++;
                first = nums[i];
            }
        }

        last = nums[n-1];
        if(first != last){
                ans.add(first+"->"+last);
            }else{
                ans.add(String.valueOf(first));
            }
        return ans;
    }
}