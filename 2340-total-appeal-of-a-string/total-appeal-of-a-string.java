class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastIdx = new int[26];
        Arrays.fill(lastIdx,-1);
        long res = 0;
        for(int i=0;i<n;i++) {
            int idx = s.charAt(i)-'a';
            res+=((long)(i-lastIdx[idx]))*(long)(n-i);
            lastIdx[idx]=i;
        }
        return res;

        
    }
}