class Solution {
    public int firstMatchingIndex(String s) {
        int index = s.length();
        for(int i=0; i<index; i++) {
            if(s.charAt(i) == s.charAt(index-i-1))
                return i;
        }
        return -1;
    }
}