class Solution {
    public int removeDuplicates(int[] arr) {
        // Brute Approach
        // Set<Integer> set = new LinkedHashSet<>();
        // for(int num : nums) {
        //     set.add(num);
        // }

        // int i = 0;
        // for(int num : set) {
        //     nums[i++] = num;
        // }
        // return i;

        // Optimal Approach
        // int i=0;
        // int n = arr.length;
        // for(int j=1; j<n; j++) {
        //     if(arr[i] != arr[j]) {
        //         arr[i+1] = arr[j];
        //         i++;
        //     }
        // }
        // return i+1;

        // int i =0;
        // int j=1;
        // while(j<arr.length) {
        //     if(arr[i] != arr[j]) {
        //         i++;
        //         arr[i] = arr[j];
        //     }
        //     j++;
        // }
        // return i+1;

        int i =0;
        int j = 1;
        while(j<arr.length) {
            if(arr[i] != arr[j]) {
                arr[i+1] = arr[j];
                i++;
            }
            j++;
        }
        return i+1;
    }
}