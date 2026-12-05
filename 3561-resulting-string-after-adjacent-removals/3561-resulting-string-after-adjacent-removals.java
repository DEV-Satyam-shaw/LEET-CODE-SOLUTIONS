class Solution {
    public String resultingString(String s) {

        StringBuilder sb = new StringBuilder();

        int n = s.length();
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            int len = sb.length();
            if(len > 0){
                char top = sb.charAt(len - 1);
                int diff = Math.abs((ch - 'a') - (top - 'a'));
                if(diff == 1 || diff == 25){
                    sb.deleteCharAt(len-1);
                    continue;
                }
            }
            sb.append(ch);
        }
       
        return sb.toString();
    }
}