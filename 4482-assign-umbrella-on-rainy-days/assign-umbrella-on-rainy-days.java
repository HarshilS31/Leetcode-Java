class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n=rain.length;
        String a = "Alice";
        String b ="Bob";
        String x ="None";
        String[] res = new String[n];
        int scoreA=0;
        int scoreB=0;
        for(int i=0;i<n;i++) {
            if(rain[i]==1) {
                if(i+1<n && rain[i+1]==1 && scoreA<=scoreB) {
                    res[i]=a;
                    scoreA++;
                }else {
                    res[i]=b;
                    scoreB++;
                }
            }
            else res[i]=x;
        }
        return res;
        
    }
}