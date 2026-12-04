class Solution {
    public int firstMatchingIndex(String s) {
        // int index = s.length();
        // for(int i=0; i<index; i++) {
        //     if(s.charAt(i) == s.charAt(index-i-1))
        //         return i;
        // }
        // return -1;
        int left =0;
        int right = s.length()-1;


        while(left <= right){
            if(s.charAt(left) == s.charAt(right)){
                return left;
            }

            left++;
            right--;
        }
        return -1;
    }
}