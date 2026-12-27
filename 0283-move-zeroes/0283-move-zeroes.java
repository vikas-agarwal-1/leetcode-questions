class Solution {
    public void moveZeroes(int[] nums) {
        // int n = nums.length;
        // int i=-1;

        // for(int j=0; j<n; j++) {
        //     if(nums[j] ==0 ) {
        //         i = j;
        //         break;
        //     }
        // }

        // if(i==-1) return;

        // for(int j=i+1; j<n; j++) {
        //     if(nums[j] != 0) {
        //         swap(nums,i,j);
        //         i++;
        //     }
        // }

        int n = nums.length;
        int j = 0;
        int i = 0;

        while(j<n) {
            if(nums[j] == 0) {
                j++;
            }
            else {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
                j++;
            }
        }
    }

    // private void swap(int nums[], int i, int j) {
    //     int temp = nums[i];
    //     nums[i] = nums[j];
    //     nums[j] = temp;
    // }
}