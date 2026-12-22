class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        int[] freq = new int[26];
        int ops = 0;
        for(int i=0;i<n;i++) freq[s.charAt(i)-'a']++;
        int unique=0;
        for(int i=0;i<26;i++) {
            if(freq[i]>0) unique++;
        }
        Arrays.sort(freq);
        if(unique<=k) return 0;
        for(int i=0;i<26;i++) {
            if(freq[i]>0) {
                ops+=freq[i];
                freq[i]=0;
                unique--;
            }
            if(unique<=k) break;
        }
        return ops;
    }
}