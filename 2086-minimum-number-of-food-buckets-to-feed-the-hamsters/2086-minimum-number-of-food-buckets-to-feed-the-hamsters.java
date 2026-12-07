class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int bucket = 0;

        for(int i = 0; i < n; i++){
            char ch = hamsters.charAt(i);
            if(ch == 'H'){
                if(i+1 < n && hamsters.charAt(i+1) == '.'){
                    bucket++;
                    i += 2;
                } else if(i-1 >= 0 && hamsters.charAt(i-1) == '.'){
                    bucket++;
                } else {
                    return -1;
                }
            } 
        }
        return bucket;
    }
}