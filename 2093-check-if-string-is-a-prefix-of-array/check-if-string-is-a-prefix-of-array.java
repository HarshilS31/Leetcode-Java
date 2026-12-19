class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int i=0;
        for(String str:words) {
            if(i==n) return true;
            int len = str.length();
            if(n-i>=len && s.substring(i,i+len).equals(str)) {
                i+=len;
            }else return false;
        }
        if(i==n) return true;
        return false;

        
    }
}