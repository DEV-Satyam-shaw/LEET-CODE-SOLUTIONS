class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;

        for(int i = 1; i < n; i += 2){
            char prevch = arr[i-1];
            int ch = arr[i] - '0';
            arr[i]= (char)(prevch + ch);
        }
        return new String(arr);
    }
}