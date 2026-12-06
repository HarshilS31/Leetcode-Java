class Solution {
    public String decryptMessage(String s) {
        String[] words = s.split(" ");
        int n = words.length;
        StringBuilder res = new StringBuilder();
        for(String str:words) {
            String[] temp = str.split("#");
            int num=Integer.parseInt(temp[1]);
            num%=26;
            for(char c : temp[0].toCharArray()) {
                if(c-'a'-num>=0) c-=num;
                else c+=(26-num);
                res.append(c);
            }
            res.append(" ");
        }
        System.out.println(res);
        return res.toString().trim();
        
    }
}