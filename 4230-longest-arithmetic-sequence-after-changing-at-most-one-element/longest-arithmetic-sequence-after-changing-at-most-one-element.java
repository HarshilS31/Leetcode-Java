class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int maxLen=3;
        int currLen=2;
        for(int i=2;i<n;i++) {
            if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2]) currLen++;
            else currLen=2;
            maxLen=Math.max(maxLen,Math.min(currLen+1,n));
        }
        currLen=3;
        for(int i=1;i<n-1;i++) {
            currLen=3;
            if((nums[i+1]-nums[i-1])%2!=0) continue;
            int d=(nums[i+1]-nums[i-1])/2;
            int j=i-1;
            while(j>0 && nums[j]-nums[j-1]==d && nums[i-1]!=nums[i]-d) {
                currLen++;
                j--;
            } 
            j=i+1;
            while(j<n-1 && nums[j+1]-nums[j]==d && nums[i]!=nums[i+1]-d) {
                currLen++;
                j++;
            }
            maxLen=Math.max(currLen,maxLen);
        }
        currLen=2;
        int d = nums[n-1]-nums[n-2];
        int j=n-2;
        while(j>0 && nums[j]-nums[j-1]==d) {
            currLen++;
            j--;
        }
        maxLen=Math.max(currLen,maxLen);
        return maxLen;

    }
}