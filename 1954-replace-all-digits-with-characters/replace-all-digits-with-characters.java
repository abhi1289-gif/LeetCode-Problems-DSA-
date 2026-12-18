class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(i%2 == 0){
                ans.append(ch);
            }
            else{
                int tem = ((int)(ch-'0'))%26;
                ans.append((char)(s.charAt(i-1) + tem));
            }
        }
        return ans.toString();
    }
}