class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if(n==1) return 0;
        long[] suffix = new long[n];
        long[] prefix = new long[n];
        for(int i=1;i<n;i++) {
            prefix[i]=nums[i-1]+prefix[i-1];
        }
        for(int j=n-2;j>=0;j--) {
            suffix[j]=nums[j+1]+suffix[j+1];
        }
        long minDiff=Integer.MAX_VALUE;
        int minIdx = 0;
        for(int i=1;i<n;i++) {
            long leftDiff = (prefix[i-1]+nums[i-1])/(i);
            long rightDiff = suffix[i-1]/(n-i);
            long currDiff = Math.abs(leftDiff-rightDiff);
            if(currDiff<minDiff) {
                minDiff=currDiff;
                minIdx=i-1;
            }
        }
        if(Math.abs((prefix[n-1]+nums[n-1])/(n))-(suffix[n-1])<minDiff) {
            minIdx = n-1;
        }
        return minIdx;
    }
}