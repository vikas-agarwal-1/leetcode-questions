class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int i = 0;
        double maxi = Integer.MIN_VALUE;
        int j = 0;
        int n = nums.length;
        double sum = 0;
        while(j<n) {
            sum += nums[j];
            // if(j-i+1 > k) {
            //     sum -= nums[i];
            //     i++;
            // }

            if(j-i+1 == k) {
                double avg = sum / k;
                 if(avg > maxi) {
                    maxi = avg;
                }
                sum -= nums[i];
                i++;
            }
            j++;
        }
        return maxi;
    }
}