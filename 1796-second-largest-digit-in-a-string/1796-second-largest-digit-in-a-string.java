class Solution {
    public int secondHighest(String s) {
        int a = -1;
        int b = -1;
        int n = s.length();

        for(int i = 0; i < n; i++){
            char x = s.charAt(i);
            if(!Character.isDigit(x)) continue;
            int d = x - '0';
            if(d > a){
                b = a;
                a = d;
            } else if(d > b && d != a){
                b = d;
            }
        }
        return b;
    }
}