class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet();

        for(int i=0; i<nums.length; i++) {
            set.add(nums[i]);
        }

        for(int num : set)  {
            int temp = num;
            int rev = 0;
            while(temp != 0) {
                int digit = temp % 10;
                rev = rev * 10 + digit;
                temp /= 10;
            }
            if(!set.contains(rev)) {
                return num;
            }
        }
        return -1;
    }
}