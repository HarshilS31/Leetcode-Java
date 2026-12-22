class Solution {
    public long extremumRatioSum(int[] nums) {
        int n = nums.length;
        long res=1;
        int count=1;
        for(int i=1;i<n;i++) {
            if(nums[i-1]==nums[i]) count++;
            else count=1;
            res+=count;   
        }
        return res;
        
        
    }
}