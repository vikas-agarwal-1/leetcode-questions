class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int n = nums.length;
        // for(int i=0; i<n; i++)  {
        //     for(int j=i+1; j<n; j++) {
        //         if(nums[i] + nums[j] == target) {
        //             return new int[] {i, j};
        //         }
        //     }
        // }
        // return new int [] {};

        // optimal approach
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<n; i++) {
            int leftNumber = target - nums[i];
            if(map.containsKey(leftNumber)) {
                return new int [] {map.get(leftNumber), i};
            }
            map.put(nums[i], i);
        }
        return new int[] {};
    }
}