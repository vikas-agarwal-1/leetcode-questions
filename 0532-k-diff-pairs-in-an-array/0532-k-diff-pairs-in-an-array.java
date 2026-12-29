class Solution {
    public int findPairs(int[] nums, int k) {
        int n = nums.length;
        
        Set<List<Integer>> set = new HashSet();

        for(int i = 0; i<n; i++) {
            for(int j = i+1; j<n; j++) {
                int num = Math.abs(nums[i] - nums[j]);
                if(num == k) {
                    List<Integer> list = new ArrayList();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    Collections.sort(list);
                    set.add(list);
                }
            }
        }
        return set.size();
    }
}