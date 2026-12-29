class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int arr[] = new int[n+m];
        int k = 0;
        int i = 0; 
        int j = 0;
        while(i < m && j < n) {
            if(nums1[i] < nums2[j]) {
                arr[k++] = nums1[i];
                i++;
            }
            else if (nums1[i] > nums2[j]) {
                arr[k++] = nums2[j];
                j++;
            }
            else {
                arr[k++] = nums1[i];
                i++;
            }
        }
        while(i < m) {
            arr[k++] = nums1[i];
            i++;
        }

        while(j < n) {
            arr[k++] = nums2[j];
            j++;
        }

        for(int p = 0; p< m + n; p++) {
            nums1[p] = arr[p];
        }
    }
}