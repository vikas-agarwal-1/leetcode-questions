class Solution {
    public int singleNumber(int[] nums) {
        // sort(nums.begin(), nums.end());
        // int n= nums.size();
        // int count;
        // for(int i=0; i<n-1; i++)
        // {
        //     if(nums[i+1] != nums[i])
        //     {
        //         count = nums[i];
        //     }
        // }
        // return count;
        // int XOR = 0;
        // for(int i=0; i<nums.length; i++) {
        //     XOR = XOR ^ nums[i];
        // }
        // return XOR;

        // using hashmap
        Map<Integer, Integer> map = new HashMap();

        for(int num : nums) {
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if(entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return -1;
    }
}